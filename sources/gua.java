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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class gua {
    public static final te9 a = js5.u(12);

    public static js5 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$-EL.reversed(Comparator$-CC.comparing(new w00((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && hic.N(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return js5.q(treeSet);
    }

    public static js5 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        js5 js5Var;
        int speakerLayoutChannelMask;
        boolean a2 = gpe.a(audioDeviceInfo.getType());
        te9 te9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return js5.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return js5.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                bmd.f("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return te9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    js5 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    js5 n = uy.n(audioDeviceInfo.getAudioDescriptors());
                    if (!n.isEmpty()) {
                        return n;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        js5 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i < 34 || audioDescriptors == null) {
                                hs5 hs5Var = js5.b;
                                js5Var = te9.e;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator<AudioDescriptor> it = audioDescriptors.iterator();
                                while (it.hasNext()) {
                                    AudioDescriptor b = v00.b(it.next());
                                    if (b.getStandard() == 2) {
                                        byte[] descriptor = b.getDescriptor();
                                        if (descriptor.length != 3) {
                                            bmd.f("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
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
                                                    r10 |= es7.V2;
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
                                js5Var = js5.q(arrayList);
                            }
                            if (!js5Var.isEmpty()) {
                                return js5Var;
                            }
                        }
                        js5 n2 = uy.n(audioDescriptors);
                        if (!n2.isEmpty()) {
                            return n2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                js5 a5 = a(audioDeviceInfo);
                if (!a5.isEmpty()) {
                    return a5;
                }
            }
        }
        return te9Var;
    }
}
