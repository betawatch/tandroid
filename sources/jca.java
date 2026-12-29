// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jca extends ma {
    public final ule d;
    public final Context e;
    public ch9 f;
    public ArrayList n;
    public boolean s;
    public kd5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public jca(ule uleVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = uleVar;
        fq9 fq9Var = new fq9(this, (byte) 5);
        cn7 c0 = cn7.c0(t9f.w0);
        c0.a.b(new j20(c0, fq9Var, (byte) 11));
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(bxb bxbVar) {
        Integer num;
        int i;
        dxb P0 = mk7.w1(t9f.w0).P0(bxbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(bxbVar.id))) == null) ? bxbVar.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // gh9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((ica) arrayList.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        ica icaVar = (ica) arrayList.get(i);
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            bda bdaVar = (bda) view;
            icaVar.getClass();
            k2d k2dVar = icaVar.c;
            if (k2dVar != null) {
                bdaVar.setUser(k2dVar);
                String str = icaVar.g;
                if (str != null) {
                    bdaVar.setSubtitle(str);
                    ane.W(bdaVar.e, yle.l5, this.d);
                }
            } else {
                g8c g8cVar = icaVar.d;
                if (g8cVar != null) {
                    if (g8cVar instanceof p8c) {
                        bdaVar.setUser(t9f.h(t9f.w0).f());
                    } else if (g8cVar instanceof q8c) {
                        bdaVar.setUser(mk7.w1(t9f.w0).b2(Long.valueOf(g8cVar.user_id)));
                    } else if (g8cVar instanceof m8c) {
                        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.chat_id));
                        bdaVar.h(F(O0), O0);
                    } else if (g8cVar instanceof i8c) {
                        bxb O02 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.channel_id));
                        bdaVar.h(F(O02), O02);
                    }
                }
            }
            bdaVar.c(icaVar.j, false);
            bdaVar.i(false, 1.0f);
            int i5 = i + 1;
            bdaVar.setDivider(i5 >= this.n.size() || ((ica) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((ica) this.n.get(i5)).a == 7) {
                bdaVar.setDivider(false);
            }
            bdaVar.setOptions(icaVar.m);
            iaf iafVar = icaVar.n;
            iaf iafVar2 = icaVar.o;
            ImageView imageView = bdaVar.J;
            ImageView imageView2 = bdaVar.H;
            boolean z2 = iafVar != null;
            bdaVar.y = z2;
            imageView2.setVisibility((z2 && bdaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(iafVar);
            z = iafVar2 != null;
            bdaVar.I = z;
            if (z && bdaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(iafVar2);
            bdaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            sca scaVar = (sca) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((ica) this.n.get(i2)).a != 7;
            scaVar.w = icaVar.e;
            scaVar.f();
            scaVar.setDivider(z);
            scaVar.c(icaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = icaVar.k;
            if (i6 < 0) {
                i6 = (int) (nm.q.y * 0.3f);
            }
            view.setLayoutParams(new oh9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((uca) view).setLetter(icaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((scb) view).b.getImageReceiver().u0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                pie pieVar = (pie) view;
                pieVar.g(yle.p6, yle.o6);
                pieVar.o(icaVar.i, icaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == icaVar.p) {
                        return;
                    }
                    nm.F2(icaVar.p);
                    frameLayout.addView(icaVar.p, euh.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        kd5 kd5Var = (kd5) view;
        if (TextUtils.equals(kd5Var.getText(), icaVar.f)) {
            String str2 = icaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            kd5Var.a(str2, icaVar.l);
        } else {
            kd5Var.setText(oz3.q(icaVar.f, kd5Var.getTextView(), null));
            if (!TextUtils.isEmpty(icaVar.g)) {
                String str3 = icaVar.g;
                hge hgeVar = icaVar.l;
                ck ckVar = kd5Var.b;
                ckVar.c(str3, false, true);
                ckVar.setOnClickListener(hgeVar);
                ckVar.setVisibility(0);
            }
        }
        this.w = kd5Var;
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kd5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new bda(this.e, this.x, this.y, this.d, this.s);
        } else {
            ule uleVar = this.d;
            if (i == 5) {
                scb scbVar = new scb(context, null, 1, uleVar);
                scbVar.d.setText(fj6.M0(2131747703, null));
                scbVar.e.setText(fj6.M0(2131745336, null));
                scbVar.a.setTranslationY(nm.M(24.0f));
                view = scbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    kd5Var = new uca(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    kd5Var = new sca(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    kd5Var = new kd5(context, uleVar);
                    kd5Var.setTag(-33024);
                    if (z) {
                        kd5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pie pieVar = new pie(context, uleVar);
                    pieVar.n = (byte) 16;
                    pieVar.y = 19;
                    view = pieVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = kd5Var;
            }
        }
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof bda) {
            ((bda) view).g(this.H, false);
        }
    }
}
