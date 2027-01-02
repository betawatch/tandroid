// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class bo2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ bo2(fq7 fq7Var, boolean z, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = z;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        ala alaVar;
        qnc y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                jo2 jo2Var = (jo2) fq7Var;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar == null) {
                    noh.f(new d41((FrameLayout) jo2Var.b, jo2Var.K0), 1, z);
                    jo2Var.m1.E(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", bvbVar.text);
                    ViewGroup viewGroup = jo2Var.b;
                    if (!equals) {
                        qm8.v((FrameLayout) viewGroup, jo2Var.K0, bvbVar, false);
                        break;
                    } else {
                        noh.f(new d41((FrameLayout) viewGroup, jo2Var.K0), 2, z);
                        jo2Var.m1.E(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) fq7Var;
                Integer num = (Integer) obj;
                bvb bvbVar2 = (bvb) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (d41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            d41.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            d41.l(pth.s(profileActivity.h1), profileActivity, z).j();
                        } else if (bvbVar2 != null) {
                            d41.c0(bvbVar2);
                        }
                    }
                    s24 s24Var = profileActivity.b2;
                    if (s24Var != null) {
                        s24Var.j();
                        break;
                    }
                }
                break;
            default:
                e9b e9bVar = (e9b) fq7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = e9bVar.c;
                if (obj != null && e9bVar.t2 == null && !e9bVar.a0 && e9bVar.I()) {
                    if (!z) {
                        e9bVar.i0(false, true);
                        e9bVar.U0.a(e9bVar.S1);
                        u69 u69Var = e9bVar.S0;
                        boolean z2 = e9bVar.S1 == 1;
                        u69Var.r0 = -1.0f;
                        u69Var.s0 = z2;
                        u69Var.invalidate();
                        e9bVar.d(false);
                        boolean z3 = obj instanceof vp6;
                        if (!z3) {
                            if (obj instanceof s5b) {
                                s5b s5bVar = (s5b) obj;
                                if (s5bVar.L == null && !s5bVar.v()) {
                                    e9bVar.i1.c("Failed to load draft");
                                    rd7.w1(i2).S1().w.b(s5bVar);
                                    break;
                                } else {
                                    s5bVar.J0 = e9bVar.z0;
                                    s5bVar.K0 = e9bVar.A0;
                                    e9bVar.S1 = s5bVar.K ? 1 : 0;
                                    s5bVar.M0 = bitmap;
                                    e9bVar.P1 = false;
                                    e9bVar.E0.n(s5bVar);
                                    e9bVar.O1 = s5bVar;
                                    if (z3) {
                                        la1.a(i2, s5bVar);
                                    }
                                    e9bVar.J(1, true);
                                }
                            }
                        } else {
                            vp6 vp6Var = (vp6) obj;
                            if (vp6Var.b && !vp6Var.d()) {
                                i = 1;
                            }
                            e9bVar.S1 = i;
                            s5b l = s5b.l(vp6Var);
                            l.M0 = bitmap;
                            l.J0 = e9bVar.z0;
                            l.K0 = e9bVar.A0;
                            l.z();
                            e9bVar.P1 = true;
                            if (e9bVar.E0.i()) {
                                e9bVar.K1 = null;
                                l.P = 1.0f;
                                if (e9bVar.E0.l(l)) {
                                    e9bVar.O1 = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
                                }
                                e9bVar.m0(true);
                            } else {
                                l.A();
                                e9bVar.O1 = l;
                                if (z3) {
                                    la1.a(i2, l);
                                }
                                e9bVar.J(1, true);
                            }
                        }
                    } else if (e9bVar.O1 != null) {
                        e9bVar.t();
                        e9bVar.O1.j = true;
                        if (obj instanceof vp6) {
                            j8b j8bVar = e9bVar.z1;
                            j8bVar.U(j8bVar.b0(((vp6) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            j8b j8bVar2 = e9bVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            j8bVar2.V1 = true;
                            m08 m08Var = j8bVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = sc4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(j8bVar2.x1, m08Var.getMeasuredWidth()) * 0.5d);
                                alaVar = new ala(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(j8bVar2.y1, m08Var.getMeasuredHeight()) * 0.5d);
                                alaVar = new ala(f * floor2, floor2);
                            }
                            ic8 ic8Var = new ic8(j8bVar2.getContext(), j8bVar2.V(), alaVar, tLObject);
                            ic8Var.setDelegate(j8bVar2);
                            m08Var.addView(ic8Var);
                            j8bVar2.W();
                            j8bVar2.U(ic8Var);
                        }
                        e9bVar.d(false);
                    }
                    av4 av4Var = e9bVar.Q0;
                    if (av4Var != null) {
                        e9bVar.p2 = av4Var.e.d0();
                        e9bVar.q2 = e9bVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}
