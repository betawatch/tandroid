// default package

import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class edb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ edb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ArrayList arrayList;
        byte b = this.a;
        jeb jebVar = this.b;
        int i3 = 0;
        switch (b) {
            case 0:
                jebVar.k();
                jebVar.X1 = false;
                int i4 = jebVar.c;
                if (jebVar.L1 == null) {
                    jebVar.p(true);
                    break;
                } else {
                    jebVar.x();
                    vcb vcbVar = new vcb(jebVar, (byte) 1);
                    if (jebVar.I1 == null) {
                        rab rabVar = jebVar.L1;
                        if (rabVar.K && !rabVar.v() && !rabVar.g) {
                            long j = rabVar.h0;
                            if (j > 0 && !rabVar.n) {
                                long j2 = (long) ((rabVar.a0 - rabVar.Z) * j);
                                if (j2 < 68999) {
                                    i = i4;
                                    arrayList = null;
                                    i2 = 0;
                                } else {
                                    arrayList = new ArrayList();
                                    rabVar.a0 = (59000.0f / rabVar.h0) + rabVar.Z;
                                    arrayList.add(rabVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (true) {
                                        i2 = i3;
                                        if (j4 < j2) {
                                            if (Math.min(j3, j2 - j4) >= 1000) {
                                                long j5 = j3;
                                                rab g = rabVar.g();
                                                float f = rabVar.Z;
                                                int i5 = i4;
                                                float f2 = rabVar.h0;
                                                g.Z = (j4 / f2) + f;
                                                g.a0 = ((j4 + r2) / f2) + rabVar.Z;
                                                g.C0 = "";
                                                j4 += j5;
                                                arrayList.add(g);
                                                i3 = i2;
                                                rabVar = rabVar;
                                                j3 = j5;
                                                i4 = i5;
                                            }
                                        }
                                    }
                                    i = i4;
                                }
                                jebVar.I1 = arrayList;
                                if (arrayList != null) {
                                    jebVar.J1 = new ArrayList();
                                    jebVar.K1 = new ArrayList();
                                    for (int i6 = i2; i6 < jebVar.I1.size(); i6 = me4.g(i6, i6, 1, jebVar.K1)) {
                                        jebVar.J1.add(Integer.valueOf(i6));
                                    }
                                }
                            }
                        }
                        i = i4;
                        i2 = 0;
                        arrayList = null;
                        jebVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = i4;
                        i2 = 0;
                    }
                    if (jebVar.I1 != null) {
                        ArrayList arrayList2 = jebVar.K1;
                        int size = arrayList2.size();
                        int i7 = i2;
                        while (i7 < size) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            Integer num = (Integer) obj;
                            if (jebVar.J1.contains(num)) {
                                rab rabVar2 = (rab) jebVar.I1.get(num.intValue());
                                rab rabVar3 = jebVar.L1;
                                if (rabVar3 == rabVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i2] = jebVar.d1.getText();
                                    ArrayList Y = ce7.s1(i).l5() ? ot6.d0(i).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i2] = jebVar.L1.C0;
                                    ArrayList Y2 = ce7.s1(i).l5() ? ot6.d0(i).Y(charSequenceArr2, true, true) : new ArrayList();
                                    rab rabVar4 = jebVar.L1;
                                    rabVar4.k = (TextUtils.equals(rabVar4.C0, charSequenceArr[i2]) && ot6.M(Y, Y2)) ? i2 : 1;
                                    jebVar.L1.C0 = new SpannableString(jebVar.d1.getText());
                                } else if (rabVar2.C0 == null) {
                                    rabVar3.k = i2;
                                    rabVar3.C0 = new SpannableString("");
                                }
                                vcbVar.a(rabVar2);
                                i2 = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {jebVar.d1.getText()};
                        ArrayList Y3 = ce7.s1(i).l5() ? ot6.d0(i).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ce7.s1(i).l5() ? ot6.d0(i).Y(new CharSequence[]{jebVar.L1.C0}, true, true) : new ArrayList();
                        rab rabVar5 = jebVar.L1;
                        rabVar5.k = (TextUtils.equals(rabVar5.C0, charSequenceArr3[0]) && ot6.M(Y3, Y4)) ? false : true;
                        jebVar.L1.C0 = new SpannableString(jebVar.d1.getText());
                        vcbVar.a(jebVar.L1);
                    }
                    long j6 = pdc.h(i).n;
                    TLRPC.InputPeer inputPeer = jebVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = fg3.m(inputPeer);
                    }
                    jebVar.L1 = null;
                    jebVar.w = true;
                    jebVar.x = j6;
                    jebVar.C2 = true;
                    jebVar.m();
                    bta btaVar = new bta(jebVar, j6, (byte) 6);
                    aeb aebVar = jebVar.y;
                    if (aebVar != null) {
                        aebVar.c(j6, btaVar);
                    } else {
                        btaVar.run();
                    }
                    ce7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            default:
                jebVar.d = false;
                gl.L3(jebVar.b);
                if (jebVar.C0 != null) {
                    if (jebVar.R1) {
                        CameraController.getInstance().stopVideoRecording(jebVar.C0.getCameraSession(), false);
                    }
                    jebVar.u(false);
                }
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.set(null);
                }
                jebVar.y();
                jebVar.x();
                File file = jebVar.H1;
                if (file != null && !jebVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                jebVar.H1 = null;
                gl.e3(new tcb(jebVar, (byte) 27), 16L);
                eeb eebVar = jebVar.G;
                if (eebVar != null) {
                    eebVar.f(false);
                }
                if (jebVar.y2 != null) {
                    jebVar.y2 = null;
                }
                jebVar.m2 = null;
                jeb jebVar2 = jeb.G2;
                if (jebVar2 != null) {
                    jebVar2.p(false);
                }
                jeb.G2 = null;
                ieb iebVar = jebVar.n;
                if (iebVar != null) {
                    iebVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                wab wabVar = jebVar.m0;
                if (wabVar != null) {
                    wabVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                xdb xdbVar = jebVar.B0;
                if (xdbVar != null) {
                    xdbVar.b();
                    break;
                }
                break;
        }
    }
}
