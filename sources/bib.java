// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bib extends oa {
    public final Context d;
    public final iwb e;
    public final zhb f;
    public hf9 h;
    public final /* synthetic */ fib n;

    public bib(fib fibVar, Context context, iwb iwbVar, zhb zhbVar, vd8 vd8Var) {
        this.n = fibVar;
        this.d = context;
        this.e = iwbVar;
        this.f = zhbVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // mf9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // mf9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((uhb) arrayList.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        fib fibVar = this.n;
        kib kibVar = fibVar.a0;
        ArrayList arrayList = fibVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        uhb uhbVar = (uhb) arrayList.get(i);
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        int i5 = i + 1;
        uhb uhbVar2 = i5 < arrayList.size() ? (uhb) arrayList.get(i5) : null;
        boolean z2 = uhbVar2 != null && ((i3 = uhbVar2.a) == i4 || (i3 == 9 && uhbVar2.q == 1));
        if (i4 == 3) {
            jib jibVar = (jib) view;
            boolean z3 = uhbVar.n;
            jibVar.d(z3, !z3);
            byte b = uhbVar.i;
            float f = 1.0f;
            if (b > 0) {
                jibVar.e(b, uhbVar.j, uhbVar.g);
                jibVar.b(false, 1.0f);
            } else {
                TLRPC.User user = uhbVar.g;
                if (user != null) {
                    jibVar.setUser(user);
                    if (uhbVar.l && !uhbVar.k) {
                        f = 0.5f;
                    }
                    jibVar.b(false, f);
                } else {
                    TLRPC.Chat chat = uhbVar.h;
                    if (chat != null) {
                        int i6 = kib.T1;
                        jibVar.a(kibVar.E0(chat), chat);
                    }
                }
            }
            if (!uhbVar.k && !uhbVar.l) {
                z = false;
            }
            jibVar.c(z, false);
            jibVar.setDivider(z2);
            jibVar.setRedCheckbox(uhbVar.m);
            jibVar.w = kibVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (uhbVar.o > 0) {
                    hf9 hf9Var = this.h;
                    i2 = Math.max(((hf9Var == null || hf9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + fibVar.U) - uhbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = uhbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new uf9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new uf9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                thb thbVar = (thb) view;
                CharSequence charSequence = uhbVar.e;
                CharSequence charSequence2 = uhbVar.f;
                thbVar.a.setText(charSequence);
                thbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                thb thbVar2 = (thb) view;
                thbVar2.a.setText(uhbVar.e);
                thbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((kbb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                wtb wtbVar = (wtb) view;
                if (uhbVar.e == null) {
                    wtbVar.setFixedSize(12);
                    wtbVar.setText(null);
                    return;
                } else {
                    wtbVar.setFixedSize(0);
                    wtbVar.setText(uhbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = uhbVar.c;
                if (b2 == 0) {
                    ((gtb) view).l(uhbVar.e, kibVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((gtb) view).l(uhbVar.e, kibVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((gtb) view).l(uhbVar.e, kibVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = uhbVar.d;
                if (bitmapDrawable != null) {
                    ((gtb) view).v(uhbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((gtb) view).q(uhbVar.e, uhbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((zk5) view).setText(uhbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = kib.T1;
                int f2 = (int) xi7.s1(kibVar.a).n4.S1.f();
                int[] a = mva.a(new int[]{0, 1, 10, 50, 100, dv7.d3, dv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(kibVar.x1, f2, 0);
                zma zmaVar = new zma((byte) 17);
                lva lvaVar = new lva();
                lvaVar.c = a;
                lvaVar.d = (byte) 20;
                lvaVar.e = zmaVar;
                ((mva) view).d(j, lvaVar, new xx9(this, (byte) 17));
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View gtbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new eib(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            iwb iwbVar = this.e;
            if (i == 3) {
                view = new jib(context, iwbVar);
            } else if (i == 4) {
                view = new thb(iwbVar, context, true);
            } else if (i == 11) {
                view = new thb(iwbVar, context, false);
            } else if (i == 8) {
                View zk5Var = new zk5(context, iwbVar);
                lxb.h(nwb.h5, iwbVar, zk5Var);
                view = zk5Var;
            } else if (i == 5) {
                kbb kbbVar = new kbb(context, null, 1, iwbVar);
                kbbVar.d.setText(kh6.M0(2131747837, null));
                kbbVar.e.setText(kh6.M0(2131745471, null));
                kbbVar.a.setTranslationY(bm.M(24.0f));
                view = kbbVar;
            } else if (i == 6) {
                View wtbVar = new wtb(context, iwbVar);
                wtbVar.setBackgroundColor(-15921907);
                view = wtbVar;
            } else {
                if (i == 7) {
                    gtbVar = new gtb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    gtbVar = new gtb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new mva(context, iwbVar) : new q82(context, (byte) 26);
                }
                view = gtbVar;
            }
        }
        return new re9(view);
    }
}
