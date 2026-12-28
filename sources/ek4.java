// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ek4 extends ma {
    public final Context d;
    public final /* synthetic */ hk4 e;

    public ek4(hk4 hk4Var, Context context) {
        this.e = hk4Var;
        this.d = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // of9
    public final int b() {
        return this.e.T.size();
    }

    @Override // of9
    public final int d(int i) {
        zj4 zj4Var = (zj4) this.e.T.get(i);
        if (zj4Var == null) {
            return 3;
        }
        return zj4Var.a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        String M0;
        int i2;
        hk4 hk4Var = this.e;
        ArrayList arrayList = hk4Var.T;
        zj4 zj4Var = (zj4) arrayList.get(i);
        if (zj4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((zj4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = kg9Var.f;
            View view = kg9Var.a;
            if (i4 == 0) {
                zl5 zl5Var = (zl5) view;
                boolean z3 = zj4Var.f;
                String str = zj4Var.d;
                if (z3) {
                    zl5Var.setText(hk4.M0(0, str, false));
                    return;
                } else {
                    zl5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                y5f y5fVar = (y5f) view;
                String str2 = zj4Var.i;
                if (str2 != null) {
                    y5fVar.e(str2, zj4Var.d, null, z2);
                    return;
                }
                long j = zj4Var.h;
                if (j > 0) {
                    qzc b2 = hk4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        y5fVar.e(b2, null, b2.bot ? ki6.M0(2131753111, null) : b2.contact ? ki6.M0(2131750715, null) : ki6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                tub O0 = hk4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (pe2.Y(O0)) {
                        M0 = ki6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = pe2.V(O0);
                        int i5 = O0.participants_count;
                        M0 = V ? ki6.H(',', "Subscribers", i5) : ki6.H(',', "Members", i5);
                    } else {
                        M0 = !pe2.t0(O0) ? (!pe2.T(O0) || O0.megagroup) ? ki6.M0(2131748280, null) : ki6.M0(2131752258, null) : (!pe2.T(O0) || O0.megagroup) ? ki6.M0(2131748277, null) : ki6.M0(2131752247, null);
                    }
                    y5fVar.e(O0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((jge) view).setText(zj4Var.d);
                        break;
                    case 7:
                        ((bk4) view).e(zj4Var.m, z2);
                        break;
                    case 8:
                        qj4 qj4Var = (qj4) view;
                        if (qj4Var.c != z2) {
                            qj4Var.c = z2;
                            qj4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        xj4 xj4Var = (xj4) view;
                        hk4Var.M = xj4Var;
                        xj4Var.e(nn.cloneSpans(hk4Var.x, -1, xj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        hk4Var.M.d(hk4Var.getUserConfig().p() ? hk4Var.I : -1, false);
                        hk4Var.M.setText(ki6.M0(2131750540, null));
                        break;
                    case 10:
                        pc8 pc8Var = (pc8) view;
                        pc8Var.setCloseAsLock(!hk4Var.getUserConfig().p());
                        pc8Var.a(hk4Var.getUserConfig().p() ? hk4Var.I : -1, false);
                        pc8Var.setOnColorClick(new av1(this, pc8Var, (byte) 24));
                        break;
                    case 11:
                        yj4 yj4Var = (yj4) view;
                        hk4Var.N = yj4Var;
                        yj4Var.setText(zj4Var.d);
                        ck ckVar = yj4Var.r;
                        ckVar.setText(zj4Var.e);
                        ckVar.setOnClickListener(zj4Var.c);
                        break;
                }
                return;
            }
            oj4 oj4Var = (oj4) view;
            boolean z4 = zj4Var.l;
            ImageView imageView = oj4Var.a;
            TextView textView = oj4Var.b;
            cke.s(imageView, z4 ? aje.k7 : aje.i6, null, PorterDuff.Mode.MULTIPLY);
            cke.X(textView, z4 ? aje.j7 : aje.k6, null);
            int i6 = zj4Var.k;
            String str3 = zj4Var.d;
            ImageView imageView2 = oj4Var.a;
            int i7 = ki6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ki6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = nm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = nm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = oj4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                oj4Var.e = Boolean.valueOf(z);
                if (oj4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? nm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(h63.h).start();
                } else {
                    textView.setTranslationX(z ? nm.M(i7 * (-7)) : 0.0f);
                }
            }
            oj4Var.d = z2;
            oj4Var.setWillNotDraw(!z2);
            oj4Var.c = i6;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        int i2;
        View view;
        int i3;
        int i4;
        int i5;
        wie wieVar2;
        wie wieVar3;
        Context context = this.d;
        hk4 hk4Var = this.e;
        switch (i) {
            case 0:
                view = new zl5(context, 22);
                break;
            case 1:
                y5f y5fVar = new y5f(context, 6, 0, false);
                y5fVar.setSelfAsSavedMessages(true);
                view = y5fVar;
                break;
            case 2:
                zua zuaVar = (zua) hk4Var.fragmentView;
                String M0 = ki6.M0(2131750655, null);
                wieVar = ((e) hk4Var).resourceProvider;
                ck4 ck4Var = new ck4(this.d, zuaVar, M0, false, 12, wieVar);
                hk4Var.O = ck4Var;
                ck4Var.r = false;
                ck4Var.s = true;
                ax3 ax3Var = ck4Var.b;
                ax3Var.getEditText().setEmojiColor(Integer.valueOf(hk4Var.getThemedColor(aje.xi)));
                ax3Var.setEmojiViewCacheType(25);
                ax3Var.setText(hk4Var.x);
                i2 = ((e) hk4Var).currentAccount;
                cn.r(i2, hk4Var.y);
                nx3 editText = ax3Var.getEditText();
                editText.addTextChangedListener(new rj());
                editText.addTextChangedListener(new u(this, (byte) 27));
                editText.setPadding(nm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                ax3Var.getEditText().setImeOptions(268435462);
                view = ck4Var;
                break;
            case 3:
                view = new yka(context, (g59) null);
                break;
            case 4:
                oj4 oj4Var = new oj4(context);
                oj4Var.d = true;
                oj4Var.e = null;
                ImageView imageView = new ImageView(context);
                oj4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                oj4Var.addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                oj4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (ki6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(ki6.a0 ? 5 : 3);
                boolean z = ki6.a0;
                oj4Var.addView(textView, nqh.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = oj4Var;
                break;
            case 5:
                ie ieVar = new ie(context, (byte) 23);
                sa9 sa9Var = new sa9(context);
                ieVar.b = sa9Var;
                sa9Var.f(R.raw.filter_new, 100, 100, null);
                sa9Var.setScaleType(ImageView.ScaleType.CENTER);
                sa9Var.d();
                ieVar.addView(sa9Var, nqh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                sa9Var.setOnClickListener(new th3(ieVar, (byte) 15));
                view = ieVar;
                break;
            case 6:
            default:
                view = new jge(context);
                break;
            case 7:
                i4 = ((e) hk4Var).currentAccount;
                view = new dk4(this, this.d, hk4Var, i4, hk4Var.r.a);
                break;
            case 8:
                view = new qj4(context);
                break;
            case 9:
                view = new xj4(hk4Var, context);
                break;
            case 10:
                Activity parentActivity = hk4Var.getParentActivity();
                i5 = ((e) hk4Var).currentAccount;
                wieVar2 = ((e) hk4Var).resourceProvider;
                view = new pc8(2, i5, wieVar2, parentActivity);
                break;
            case 11:
                wieVar3 = ((e) hk4Var).resourceProvider;
                view = new yj4(context, wieVar3);
                break;
        }
        return new ue9(view);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        xj4 xj4Var = (xj4) kg9Var.a;
        hk4 hk4Var = this.e;
        xj4Var.e(nn.cloneSpans(hk4Var.x, -1, hk4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        if (kg9Var.f == 2) {
            dx3 dx3Var = (dx3) kg9Var.a;
            dx3Var.b.m(true);
            dx3Var.b.l();
        }
    }
}
