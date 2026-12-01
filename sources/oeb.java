// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class oeb extends ka {
    public final Context d;
    public final ysb e;
    public final meb f;
    public tb9 h;
    public final /* synthetic */ teb n;

    public oeb(teb tebVar, Context context, ysb ysbVar, meb mebVar, ja8 ja8Var) {
        this.n = tebVar;
        this.d = context;
        this.e = ysbVar;
        this.f = mebVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // bc9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((ieb) arrayList.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        teb tebVar = this.n;
        yeb yebVar = tebVar.a0;
        ArrayList arrayList = tebVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ieb iebVar = (ieb) arrayList.get(i);
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        int i5 = i + 1;
        ieb iebVar2 = i5 < arrayList.size() ? (ieb) arrayList.get(i5) : null;
        boolean z2 = iebVar2 != null && ((i3 = iebVar2.a) == i4 || (i3 == 9 && iebVar2.q == 1));
        if (i4 == 3) {
            xeb xebVar = (xeb) view;
            boolean z3 = iebVar.n;
            xebVar.d(z3, !z3);
            byte b = iebVar.i;
            float f = 1.0f;
            if (b > 0) {
                xebVar.e(b, iebVar.j, iebVar.g);
                xebVar.b(false, 1.0f);
            } else {
                TLRPC.User user = iebVar.g;
                if (user != null) {
                    xebVar.setUser(user);
                    if (iebVar.l && !iebVar.k) {
                        f = 0.5f;
                    }
                    xebVar.b(false, f);
                } else {
                    TLRPC.Chat chat = iebVar.h;
                    if (chat != null) {
                        int i6 = yeb.T1;
                        xebVar.a(yebVar.E0(chat), chat);
                    }
                }
            }
            if (!iebVar.k && !iebVar.l) {
                z = false;
            }
            xebVar.c(z, false);
            xebVar.setDivider(z2);
            xebVar.setRedCheckbox(iebVar.m);
            xebVar.w = yebVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (iebVar.o > 0) {
                    tb9 tb9Var = this.h;
                    i2 = Math.max(((tb9Var == null || tb9Var.getMeasuredHeight() <= 0) ? gl.q.y : this.h.getMeasuredHeight() + tebVar.U) - iebVar.o, gl.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = iebVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (gl.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new kc9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new kc9(-1, Math.min(gl.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                heb hebVar = (heb) view;
                CharSequence charSequence = iebVar.e;
                CharSequence charSequence2 = iebVar.f;
                hebVar.a.setText(charSequence);
                hebVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                heb hebVar2 = (heb) view;
                hebVar2.a.setText(iebVar.e);
                hebVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((z7b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                lqb lqbVar = (lqb) view;
                if (iebVar.e == null) {
                    lqbVar.setFixedSize(12);
                    lqbVar.setText(null);
                    return;
                } else {
                    lqbVar.setFixedSize(0);
                    lqbVar.setText(iebVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = iebVar.c;
                if (b2 == 0) {
                    ((vpb) view).l(iebVar.e, yebVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((vpb) view).l(iebVar.e, yebVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((vpb) view).l(iebVar.e, yebVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = iebVar.d;
                if (bitmapDrawable != null) {
                    ((vpb) view).v(iebVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((vpb) view).q(iebVar.e, iebVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((mi5) view).setText(iebVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = yeb.T1;
                int f2 = (int) fg7.s1(yebVar.a).l4.Q1.f();
                int[] a = asa.a(new int[]{0, 1, 10, 50, 100, nr7.d3, nr7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(yebVar.x1, f2, 0);
                vka vkaVar = new vka((byte) 14);
                zra zraVar = new zra();
                zraVar.c = a;
                zraVar.d = (byte) 20;
                zraVar.e = vkaVar;
                ((asa) view).d(j, zraVar, new km9(this, (byte) 17));
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vpbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new seb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            ysb ysbVar = this.e;
            if (i == 3) {
                view = new xeb(context, ysbVar);
            } else if (i == 4) {
                view = new heb(ysbVar, context, true);
            } else if (i == 11) {
                view = new heb(ysbVar, context, false);
            } else if (i == 8) {
                View mi5Var = new mi5(context, ysbVar);
                aub.h(ctb.h5, ysbVar, mi5Var);
                view = mi5Var;
            } else if (i == 5) {
                z7b z7bVar = new z7b(context, null, 1, ysbVar);
                z7bVar.d.setText(ve6.M0(2131747890, null));
                z7bVar.e.setText(ve6.M0(2131745527, null));
                z7bVar.a.setTranslationY(gl.M(24.0f));
                view = z7bVar;
            } else if (i == 6) {
                View lqbVar = new lqb(context, ysbVar);
                lqbVar.setBackgroundColor(-15921907);
                view = lqbVar;
            } else {
                if (i == 7) {
                    vpbVar = new vpb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    vpbVar = new vpb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new asa(context, ysbVar) : new u72(context, (byte) 26);
                }
                view = vpbVar;
            }
        }
        return new db9(view);
    }
}
