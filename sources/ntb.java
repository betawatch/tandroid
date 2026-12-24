// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ntb extends oa {
    public final Context d;
    public final h8c e;
    public final ltb f;
    public uo9 h;
    public final /* synthetic */ rtb n;

    public ntb(rtb rtbVar, Context context, h8c h8cVar, ltb ltbVar, xm8 xm8Var) {
        this.n = rtbVar;
        this.d = context;
        this.e = h8cVar;
        this.f = ltbVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // zo9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((htb) arrayList.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        rtb rtbVar = this.n;
        wtb wtbVar = rtbVar.d0;
        ArrayList arrayList = rtbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        htb htbVar = (htb) arrayList.get(i);
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        int i5 = i + 1;
        htb htbVar2 = i5 < arrayList.size() ? (htb) arrayList.get(i5) : null;
        boolean z2 = htbVar2 != null && ((i3 = htbVar2.a) == i4 || (i3 == 9 && htbVar2.q == 1));
        if (i4 == 3) {
            vtb vtbVar = (vtb) view;
            boolean z3 = htbVar.n;
            vtbVar.d(z3, !z3);
            byte b = htbVar.i;
            float f = 1.0f;
            if (b > 0) {
                vtbVar.e(b, htbVar.j, htbVar.g);
                vtbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = htbVar.g;
                if (user != null) {
                    vtbVar.setUser(user);
                    if (htbVar.l && !htbVar.k) {
                        f = 0.5f;
                    }
                    vtbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = htbVar.h;
                    if (chat != null) {
                        int i6 = wtb.W1;
                        vtbVar.a(wtbVar.F0(chat), chat);
                    }
                }
            }
            if (!htbVar.k && !htbVar.l) {
                z = false;
            }
            vtbVar.c(z, false);
            vtbVar.setDivider(z2);
            vtbVar.setRedCheckbox(htbVar.m);
            vtbVar.w = wtbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (htbVar.o > 0) {
                    uo9 uo9Var = this.h;
                    i2 = Math.max(((uo9Var == null || uo9Var.getMeasuredHeight() <= 0) ? cn.q.y : this.h.getMeasuredHeight() + rtbVar.a0) - htbVar.o, cn.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = htbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (cn.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new hp9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new hp9(-1, Math.min(cn.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                gtb gtbVar = (gtb) view;
                CharSequence charSequence = htbVar.e;
                CharSequence charSequence2 = htbVar.f;
                gtbVar.a.setText(charSequence);
                gtbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                gtb gtbVar2 = (gtb) view;
                gtbVar2.a.setText(htbVar.e);
                gtbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((omb) view).b.getImageReceiver().v0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                s5c s5cVar = (s5c) view;
                if (htbVar.e == null) {
                    s5cVar.setFixedSize(12);
                    s5cVar.setText(null);
                    return;
                } else {
                    s5cVar.setFixedSize(0);
                    s5cVar.setText(htbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = htbVar.c;
                if (b2 == 0) {
                    ((c5c) view).l(htbVar.e, wtbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((c5c) view).l(htbVar.e, wtbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((c5c) view).l(htbVar.e, wtbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = htbVar.d;
                if (bitmapDrawable != null) {
                    ((c5c) view).v(htbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((c5c) view).q(htbVar.e, htbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((xr5) view).setText(htbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = wtb.W1;
                int f2 = (int) pq7.v1(wtbVar.a).r4.W1.f();
                int[] a = n6b.a(new int[]{0, 1, 10, 50, 100, j38.d3, j38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(wtbVar.A1, f2, 0);
                vga vgaVar = new vga((byte) 25);
                m6b m6bVar = new m6b();
                m6bVar.c = a;
                m6bVar.d = (byte) 20;
                m6bVar.e = vgaVar;
                ((n6b) view).d(j, m6bVar, new fz9(this, (byte) 21));
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View c5cVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new qtb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            h8c h8cVar = this.e;
            if (i == 3) {
                view = new vtb(context, h8cVar);
            } else if (i == 4) {
                view = new gtb(h8cVar, context, true);
            } else if (i == 11) {
                view = new gtb(h8cVar, context, false);
            } else if (i == 8) {
                View xr5Var = new xr5(context, h8cVar);
                n9c.h(l8c.b5, h8cVar, xr5Var);
                view = xr5Var;
            } else if (i == 5) {
                omb ombVar = new omb(context, null, 1, h8cVar);
                ombVar.d.setText(xo6.M0(2131747733, null));
                ombVar.e.setText(xo6.M0(2131745366, null));
                ombVar.a.setTranslationY(cn.M(24.0f));
                view = ombVar;
            } else if (i == 6) {
                View s5cVar = new s5c(context, h8cVar);
                s5cVar.setBackgroundColor(-15921907);
                view = s5cVar;
            } else {
                if (i == 7) {
                    c5cVar = new c5c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    c5cVar = new c5c(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new n6b(context, h8cVar) : new na2(context, (byte) 26);
                }
                view = c5cVar;
            }
        }
        return new eo9(view);
    }
}
