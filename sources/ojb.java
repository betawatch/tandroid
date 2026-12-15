// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ojb extends oa {
    public final Context d;
    public final yxb e;
    public final mjb f;
    public dg9 h;
    public final /* synthetic */ sjb n;

    public ojb(sjb sjbVar, Context context, yxb yxbVar, mjb mjbVar, se8 se8Var) {
        this.n = sjbVar;
        this.d = context;
        this.e = yxbVar;
        this.f = mjbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // ig9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // ig9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((ijb) arrayList.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        sjb sjbVar = this.n;
        yjb yjbVar = sjbVar.a0;
        ArrayList arrayList = sjbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ijb ijbVar = (ijb) arrayList.get(i);
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = true;
        int i5 = i + 1;
        ijb ijbVar2 = i5 < arrayList.size() ? (ijb) arrayList.get(i5) : null;
        boolean z2 = ijbVar2 != null && ((i3 = ijbVar2.a) == i4 || (i3 == 9 && ijbVar2.q == 1));
        if (i4 == 3) {
            xjb xjbVar = (xjb) view;
            boolean z3 = ijbVar.n;
            xjbVar.d(z3, !z3);
            byte b = ijbVar.i;
            float f = 1.0f;
            if (b > 0) {
                xjbVar.e(b, ijbVar.j, ijbVar.g);
                xjbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = ijbVar.g;
                if (user != null) {
                    xjbVar.setUser(user);
                    if (ijbVar.l && !ijbVar.k) {
                        f = 0.5f;
                    }
                    xjbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = ijbVar.h;
                    if (chat != null) {
                        int i6 = yjb.T1;
                        xjbVar.a(yjbVar.E0(chat), chat);
                    }
                }
            }
            if (!ijbVar.k && !ijbVar.l) {
                z = false;
            }
            xjbVar.c(z, false);
            xjbVar.setDivider(z2);
            xjbVar.setRedCheckbox(ijbVar.m);
            xjbVar.w = yjbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (ijbVar.o > 0) {
                    dg9 dg9Var = this.h;
                    i2 = Math.max(((dg9Var == null || dg9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + sjbVar.U) - ijbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = ijbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new qg9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new qg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                hjb hjbVar = (hjb) view;
                CharSequence charSequence = ijbVar.e;
                CharSequence charSequence2 = ijbVar.f;
                hjbVar.a.setText(charSequence);
                hjbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                hjb hjbVar2 = (hjb) view;
                hjbVar2.a.setText(ijbVar.e);
                hjbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((wcb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                mvb mvbVar = (mvb) view;
                if (ijbVar.e == null) {
                    mvbVar.setFixedSize(12);
                    mvbVar.setText(null);
                    return;
                } else {
                    mvbVar.setFixedSize(0);
                    mvbVar.setText(ijbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = ijbVar.c;
                if (b2 == 0) {
                    ((wub) view).l(ijbVar.e, yjbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((wub) view).l(ijbVar.e, yjbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((wub) view).l(ijbVar.e, yjbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = ijbVar.d;
                if (bitmapDrawable != null) {
                    ((wub) view).v(ijbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((wub) view).q(ijbVar.e, ijbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((vl5) view).setText(ijbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = yjb.T1;
                int f2 = (int) lj7.s1(yjbVar.a).n4.Q1.f();
                int[] a = rwa.a(new int[]{0, 1, 10, 50, 100, rv7.d3, rv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(yjbVar.x1, f2, 0);
                jja jjaVar = new jja((byte) 20);
                qwa qwaVar = new qwa();
                qwaVar.c = a;
                qwaVar.d = (byte) 20;
                qwaVar.e = jjaVar;
                ((rwa) view).d(j, qwaVar, new hp9(this, (byte) 19));
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new rjb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            yxb yxbVar = this.e;
            if (i == 3) {
                view = new xjb(context, yxbVar);
            } else if (i == 4) {
                view = new hjb(yxbVar, context, true);
            } else if (i == 11) {
                view = new hjb(yxbVar, context, false);
            } else if (i == 8) {
                View vl5Var = new vl5(context, yxbVar);
                ezb.h(cyb.b5, yxbVar, vl5Var);
                view = vl5Var;
            } else if (i == 5) {
                wcb wcbVar = new wcb(context, null, 1, yxbVar);
                wcbVar.d.setText(hi6.M0(2131747813, null));
                wcbVar.e.setText(hi6.M0(2131745447, null));
                wcbVar.a.setTranslationY(bm.M(24.0f));
                view = wcbVar;
            } else if (i == 6) {
                View mvbVar = new mvb(context, yxbVar);
                mvbVar.setBackgroundColor(-15921907);
                view = mvbVar;
            } else {
                if (i == 7) {
                    wubVar = new wub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    wubVar = new wub(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new rwa(context, yxbVar) : new n82(context, (byte) 26);
                }
                view = wubVar;
            }
        }
        return new nf9(view);
    }
}
