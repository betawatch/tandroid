// default package

import android.graphics.RectF;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qnc b;
    public final /* synthetic */ qzb c;
    public final /* synthetic */ qzb d;
    public final /* synthetic */ hbd e;
    public final /* synthetic */ qnc f;
    public final /* synthetic */ double h;
    public final /* synthetic */ String n;
    public final /* synthetic */ ip5 r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ni1(e eVar, qzb qzbVar, qzb qzbVar2, hbd hbdVar, qnc qncVar, qnc qncVar2, double d, String str, byte b) {
        this.a = b;
        this.r = (ip5) eVar;
        this.c = qzbVar;
        this.d = qzbVar2;
        this.e = hbdVar;
        this.b = qncVar;
        this.f = qncVar2;
        this.h = d;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        hbd hbdVar = this.e;
        qzb qzbVar = this.d;
        qzb qzbVar2 = this.c;
        byte b2 = 1;
        qnc qncVar = this.f;
        qnc qncVar2 = this.b;
        ip5 ip5Var = this.r;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) ip5Var;
                if (qzbVar2 != null || qzbVar != null) {
                    xi1Var.p0 = qzbVar2;
                    xi1Var.q0 = qzbVar;
                    xi1Var.r0 = hbdVar;
                    xi1Var.s0 = str;
                    xi1Var.t0 = d;
                    if (xi1Var.u0) {
                        bf bfVar = xi1Var.y0;
                        if (bfVar != null) {
                            try {
                                bfVar.dismiss();
                                xi1Var.y0 = null;
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                        xi1Var.t0(false);
                        xi1Var.v0 = false;
                        xi1Var.n0();
                    }
                    xi1Var.p0(false, true);
                    xi1Var.h.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation = qncVar2.location;
                    xi1Var.y = fileLocation;
                    xi1Var.H = qncVar.location;
                    xi1Var.e.m(vo5.e(fileLocation), "50_50", xi1Var.s, null);
                    xi1Var.p0(true, false);
                    break;
                }
            case 1:
                b92 b92Var = (b92) ip5Var;
                TLRPC.FileLocation fileLocation2 = qncVar2.location;
                b92Var.z0 = fileLocation2;
                qzb qzbVar3 = this.c;
                qzb qzbVar4 = this.d;
                hbd hbdVar2 = this.e;
                if (qzbVar3 != null || qzbVar4 != null || hbdVar2 != null) {
                    long j = b92Var.G0;
                    double d2 = this.h;
                    if (j != 0) {
                        w8d w8dVar = b92Var.H0;
                        if (w8dVar != null) {
                            w8dVar.photo = new v9d();
                            u9d u9dVar = b92Var.H0.photo;
                            u9dVar.photo_id = qzbVar3 != null ? qzbVar3.id : qzbVar4 != null ? qzbVar4.id : 0L;
                            u9dVar.photo_big = qncVar.location;
                            u9dVar.photo_small = qncVar2.location;
                            b92Var.getMessagesController().n4(b92Var.H0, true, false);
                        }
                        kle kleVar = new kle();
                        if (qzbVar3 != null) {
                            kleVar.file = qzbVar3;
                        }
                        if (qzbVar4 != null) {
                            kleVar.video = qzbVar4;
                            kleVar.video_start_ts = d2;
                            kleVar.flags |= 4;
                        }
                        if (hbdVar2 != null) {
                            kleVar.video_emoji_markup = hbdVar2;
                        }
                        kleVar.bot = b92Var.getMessagesController().u1(b92Var.H0);
                        b92Var.getConnectionsManager().sendRequest(kleVar, new s82(b92Var, b2));
                    } else {
                        b92Var.getMessagesController().z(b92Var.A0, null, qzbVar3, qzbVar4, hbdVar2, d2, this.n, qncVar2.location, qncVar.location, null);
                    }
                    if (b92Var.R0) {
                        try {
                            bf bfVar2 = b92Var.b;
                            if (bfVar2 != null && bfVar2.isShowing()) {
                                b92Var.b.dismiss();
                                b92Var.b = null;
                            }
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        b92Var.S0 = false;
                        b92Var.a.performClick();
                    }
                    b92Var.A0(false, true);
                    break;
                } else {
                    id0 id0Var = b92Var.e;
                    vo5 e3 = vo5.e(fileLocation2);
                    md0 md0Var = b92Var.r;
                    Object obj = b92Var.H0;
                    if (obj == null) {
                        obj = b92Var.B0;
                    }
                    id0Var.m(e3, "50_50", md0Var, obj);
                    b92Var.g0.o(R.drawable.msg_addphoto, md6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (b92Var.W0 == null) {
                        b92Var.W0 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                    }
                    b92Var.g0.e.setTranslationX(-pm.M(8.0f));
                    b92Var.g0.e.setAnimation(b92Var.W0);
                    b92Var.A0(true, false);
                    break;
                }
                break;
            case 2:
                kn2 kn2Var = (kn2) ip5Var;
                TLRPC.FileLocation fileLocation3 = qncVar2.location;
                kn2Var.K = fileLocation3;
                qzb qzbVar5 = this.c;
                qzb qzbVar6 = this.d;
                hbd hbdVar3 = this.e;
                if (qzbVar5 == null && qzbVar6 == null && hbdVar3 == null) {
                    kn2Var.x.m(vo5.e(fileLocation3), "50_50", kn2Var.I, kn2Var.M);
                    kn2Var.l0(true, false);
                } else {
                    kn2Var.getMessagesController().z(kn2Var.c, null, qzbVar5, qzbVar6, hbdVar3, this.h, this.n, qncVar2.location, qncVar.location, null);
                    kn2Var.l0(false, true);
                }
                kn2Var.e.j3.O(true);
                break;
            case 3:
                gb5 gb5Var = (gb5) ip5Var;
                long j2 = gb5Var.e;
                vb5 vb5Var = gb5Var.f;
                l5 l5Var = vb5Var.m1;
                qzb qzbVar7 = this.c;
                qzb qzbVar8 = this.d;
                hbd hbdVar4 = this.e;
                if (qzbVar7 != null || qzbVar8 != null || hbdVar4 != null) {
                    double d3 = this.h;
                    String str2 = this.n;
                    if (j2 <= 0) {
                        rd7.w1(l5Var.a).z(-j2, null, qzbVar7, qzbVar8, hbdVar4, d3, str2, qncVar2.location, qncVar.location, new c55(gb5Var, (byte) 7));
                        break;
                    } else {
                        kle kleVar2 = new kle();
                        if (qzbVar7 != null) {
                            kleVar2.file = qzbVar7;
                        }
                        if (qzbVar8 != null) {
                            kleVar2.video = qzbVar8;
                            kleVar2.video_start_ts = d3;
                            kleVar2.flags |= 4;
                        }
                        if (hbdVar4 != null) {
                            kleVar2.video_emoji_markup = hbdVar4;
                        }
                        ConnectionsManager.getInstance(l5Var.a).sendRequest(kleVar2, new fx3(gb5Var, str2, (byte) 10));
                        break;
                    }
                } else {
                    gb5Var.c = qncVar2.location;
                    TLRPC.FileLocation fileLocation4 = qncVar.location;
                    gb5Var.b = fileLocation4;
                    vo5 e4 = vo5.e(fileLocation4);
                    gb5Var.d = e4;
                    vb5Var.k1.A(e4, vo5.e(gb5Var.c));
                    pm.a4(vb5Var.I1);
                    break;
                }
            case 4:
                ue5 ue5Var = (ue5) ip5Var;
                if (qzbVar2 != null || qzbVar != null || hbdVar != null) {
                    ue5Var.H = qzbVar2;
                    ue5Var.I = qzbVar;
                    ue5Var.J = hbdVar;
                    ue5Var.K = str;
                    ue5Var.L = d;
                    if (ue5Var.N) {
                        ue5Var.getMessagesController().S(ue5Var.c.getText().toString(), ue5Var.M, null, ue5Var.R, ue5Var.U, ue5Var.W, ue5Var.V, ue5Var.Y, ue5Var);
                    }
                    ue5Var.k0(false, true);
                    ue5Var.f.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation5 = qncVar2.location;
                    ue5Var.x = fileLocation5;
                    ue5Var.y = qncVar.location;
                    ue5Var.d.m(vo5.e(fileLocation5), "50_50", ue5Var.r, null);
                    ue5Var.k0(true, false);
                    break;
                }
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) ip5Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
            default:
                ((xaa) ip5Var).l0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
        }
    }

    public /* synthetic */ ni1(kn2 kn2Var, qnc qncVar, qzb qzbVar, qzb qzbVar2, hbd hbdVar, double d, String str, qnc qncVar2) {
        this.a = (byte) 2;
        this.r = kn2Var;
        this.b = qncVar;
        this.c = qzbVar;
        this.d = qzbVar2;
        this.e = hbdVar;
        this.h = d;
        this.n = str;
        this.f = qncVar2;
    }

    public /* synthetic */ ni1(gb5 gb5Var, qzb qzbVar, qzb qzbVar2, hbd hbdVar, double d, String str, qnc qncVar, qnc qncVar2) {
        this.a = (byte) 3;
        this.r = gb5Var;
        this.c = qzbVar;
        this.d = qzbVar2;
        this.e = hbdVar;
        this.h = d;
        this.n = str;
        this.b = qncVar;
        this.f = qncVar2;
    }

    public /* synthetic */ ni1(b92 b92Var, qnc qncVar, qzb qzbVar, qzb qzbVar2, hbd hbdVar, qnc qncVar2, double d, String str) {
        this.a = (byte) 1;
        this.r = b92Var;
        this.b = qncVar;
        this.c = qzbVar;
        this.d = qzbVar2;
        this.e = hbdVar;
        this.f = qncVar2;
        this.h = d;
        this.n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ni1(e eVar, qzb qzbVar, qzb qzbVar2, hbd hbdVar, String str, double d, qnc qncVar, qnc qncVar2, byte b) {
        this.a = b;
        this.r = (ip5) eVar;
        this.c = qzbVar;
        this.d = qzbVar2;
        this.e = hbdVar;
        this.n = str;
        this.h = d;
        this.b = qncVar;
        this.f = qncVar2;
    }
}
