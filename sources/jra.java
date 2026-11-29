// default package

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import j$.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class jra {
    public static final bc9 a = kq5.u(12);

    public static kq5 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$-EL.reversed(Comparator$-CC.comparing(new x00((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && ifc.N(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return kq5.q(treeSet);
    }

    public static kq5 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        kq5 kq5Var;
        int speakerLayoutChannelMask;
        boolean a2 = rle.a(audioDeviceInfo.getType());
        bc9 bc9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return kq5.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return kq5.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                rid.f("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return bc9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    kq5 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    kq5 l = y00.l(audioDeviceInfo.getAudioDescriptors());
                    if (!l.isEmpty()) {
                        return l;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        kq5 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i < 34 || audioDescriptors == null) {
                                iq5 iq5Var = kq5.b;
                                kq5Var = bc9.e;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator<AudioDescriptor> it = audioDescriptors.iterator();
                                while (it.hasNext()) {
                                    AudioDescriptor b = w00.b(it.next());
                                    if (b.getStandard() == 2) {
                                        byte[] descriptor = b.getDescriptor();
                                        if (descriptor.length != 3) {
                                            rid.f("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                        } else {
                                            if (Build.VERSION.SDK_INT >= 34 && descriptor.length == 3) {
                                                byte b2 = descriptor[0];
                                                r10 = (b2 & 1) != 0 ? 12 : 0;
                                                if ((b2 & 2) != 0) {
                                                    r10 |= 32;
                                                }
                                                if ((b2 & 4) != 0) {
                                                    r10 |= 16;
                                                }
                                                if ((b2 & 8) != 0) {
                                                    r10 |= op7.V2;
                                                }
                                                if ((b2 & 16) != 0) {
                                                    r10 |= 1024;
                                                }
                                                if ((b2 & 32) != 0) {
                                                    r10 |= 768;
                                                }
                                                if ((b2 & 128) != 0) {
                                                    r10 |= 201326592;
                                                }
                                                byte b3 = descriptor[1];
                                                if ((b3 & 1) != 0) {
                                                    r10 |= 81920;
                                                }
                                                if ((b3 & 2) != 0) {
                                                    r10 |= TLObject.FLAG_13;
                                                }
                                                if ((b3 & 4) != 0) {
                                                    r10 |= 32768;
                                                }
                                                if ((b3 & 8) != 0) {
                                                    r10 |= 6144;
                                                }
                                                if ((b3 & 16) != 0) {
                                                    r10 |= 33554432;
                                                }
                                                if ((b3 & 32) != 0) {
                                                    r10 |= 262144;
                                                }
                                                if ((b3 & 64) != 0) {
                                                    r10 |= 6144;
                                                }
                                                if ((b3 & 128) != 0) {
                                                    r10 |= 3145728;
                                                }
                                                byte b4 = descriptor[2];
                                                if ((b4 & 1) != 0) {
                                                    r10 |= 655360;
                                                }
                                                if ((b4 & 2) != 0) {
                                                    r10 |= TLObject.FLAG_23;
                                                }
                                                if ((b4 & 4) != 0) {
                                                    r10 |= 20971520;
                                                }
                                            }
                                            arrayList.add(Integer.valueOf(r10));
                                        }
                                    }
                                }
                                List.-EL.sort(arrayList, new ta((byte) 3));
                                kq5Var = kq5.q(arrayList);
                            }
                            if (!kq5Var.isEmpty()) {
                                return kq5Var;
                            }
                        }
                        kq5 l2 = y00.l(audioDescriptors);
                        if (!l2.isEmpty()) {
                            return l2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                kq5 a5 = a(audioDeviceInfo);
                if (!a5.isEmpty()) {
                    return a5;
                }
            }
        }
        return bc9Var;
    }
}
