// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cw2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ew2 b;

    public cw2(ew2 ew2Var, boolean z) {
        this.b = ew2Var;
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00fa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        File file2;
        String str;
        String t;
        File L;
        dsb dsbVar;
        ew2 ew2Var = this.b;
        int i = ew2Var.d;
        byte b = ew2Var.T;
        String str2 = null;
        if (b == 5 || b == 3) {
            dsb dsbVar2 = ew2Var.P;
            if (dsbVar2 != null) {
                str2 = sc4.t(null, dsbVar2);
                sc4.I(i);
                file = sc4.L(ew2Var.P);
            } else {
                if (ew2Var.N.content instanceof tcd) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Utilities.a(ew2Var.N.content.url));
                    sb.append(".");
                    sb.append(uo5.x(ew2Var.N.content.url, ew2Var.T == 5 ? "mp3" : "ogg"));
                    str2 = sb.toString();
                    file = new File(sc4.B(4), str2);
                }
                str = null;
                file2 = null;
            }
            file2 = file;
            str = str2;
        } else {
            if (ew2Var.U) {
                ghb ghbVar = ew2Var.N;
                if (ghbVar != null) {
                    dsb dsbVar3 = ghbVar.document;
                    if (dsbVar3 instanceof rsb) {
                        t = sc4.t(null, dsbVar3);
                        sc4.I(i);
                        L = sc4.L(ew2Var.N.document);
                    } else {
                        TLRPC.Photo photo = ghbVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            qnc y = sc4.y(photo.sizes, pm.b1(false), true, null, false);
                            ew2Var.S = y;
                            t = sc4.t(null, y);
                            sc4.I(i);
                            L = sc4.L(ew2Var.S);
                        } else if (ghbVar.content instanceof tcd) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Utilities.a(ew2Var.N.content.url));
                            sb2.append(".");
                            scd scdVar = ew2Var.N.content;
                            sb2.append(uo5.x(scdVar.url, sc4.J(scdVar.mime_type)));
                            t = sb2.toString();
                            L = new File(sc4.B(4), t);
                            if (ew2Var.T == 2) {
                                scd scdVar2 = ew2Var.N.thumb;
                                if ((scdVar2 instanceof tcd) && "video/mp4".equals(scdVar2.mime_type)) {
                                    t = null;
                                }
                            }
                        } else {
                            if (ghbVar.thumb instanceof tcd) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(Utilities.a(ew2Var.N.thumb.url));
                                sb3.append(".");
                                scd scdVar3 = ew2Var.N.thumb;
                                sb3.append(uo5.x(scdVar3.url, sc4.J(scdVar3.mime_type)));
                                t = sb3.toString();
                                L = new File(sc4.B(4), t);
                            }
                            L = null;
                            t = null;
                        }
                    }
                    dsbVar = ew2Var.P;
                    if (dsbVar == null && ew2Var.T == 2 && n57.N0(dsbVar) != null) {
                        file2 = L;
                        str = str2;
                    } else {
                        file2 = L;
                        str = t;
                    }
                } else {
                    dsb dsbVar4 = ew2Var.P;
                    if (dsbVar4 != null) {
                        t = sc4.t(null, dsbVar4);
                        sc4.I(i);
                        L = sc4.L(ew2Var.P);
                        dsbVar = ew2Var.P;
                        if (dsbVar == null) {
                        }
                        file2 = L;
                        str = t;
                    }
                    L = null;
                    t = null;
                    dsbVar = ew2Var.P;
                    if (dsbVar == null) {
                    }
                    file2 = L;
                    str = t;
                }
            }
            str = null;
            file2 = null;
        }
        pm.h3(new xa1(this, str, file2, !TextUtils.isEmpty(str) && file2.exists(), this.a));
    }
}
