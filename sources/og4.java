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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class og4 extends la {
    public final Context d;
    public final /* synthetic */ rg4 e;

    public og4(rg4 rg4Var, Context context) {
        this.e = rg4Var;
        this.d = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // aa9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // aa9
    public final int d(int i) {
        ig4 ig4Var = (ig4) this.e.Q.get(i);
        if (ig4Var == null) {
            return 3;
        }
        return ig4Var.a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String M0;
        int i2;
        rg4 rg4Var = this.e;
        ArrayList arrayList = rg4Var.Q;
        ig4 ig4Var = (ig4) arrayList.get(i);
        if (ig4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ig4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = xa9Var.f;
            View view = xa9Var.a;
            if (i4 == 0) {
                fh5 fh5Var = (fh5) view;
                boolean z3 = ig4Var.f;
                String str = ig4Var.d;
                if (z3) {
                    fh5Var.setText(rg4.E0(0, str, false));
                    return;
                } else {
                    fh5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                xdc xdcVar = (xdc) view;
                String str2 = ig4Var.i;
                if (str2 != null) {
                    xdcVar.d(str2, ig4Var.d, null, z2);
                    return;
                }
                long j = ig4Var.h;
                if (j > 0) {
                    TLRPC.User Y1 = rg4Var.getMessagesController().Y1(Long.valueOf(j));
                    if (Y1 != null) {
                        xdcVar.d(Y1, null, Y1.bot ? nd6.M0(2131753117, null) : Y1.contact ? nd6.M0(2131750725, null) : nd6.M0(2131750652, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = rg4Var.getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    if (de2.Y(N0)) {
                        M0 = nd6.M0(2131751923, null);
                    } else if (N0.participants_count != 0) {
                        boolean V = de2.V(N0);
                        int i5 = N0.participants_count;
                        M0 = V ? nd6.H(',', "Subscribers", i5) : nd6.H(',', "Members", i5);
                    } else {
                        M0 = !de2.t0(N0) ? (!de2.T(N0) || N0.megagroup) ? nd6.M0(2131748363, null) : nd6.M0(2131752267, null) : (!de2.T(N0) || N0.megagroup) ? nd6.M0(2131748360, null) : nd6.M0(2131752256, null);
                    }
                    xdcVar.d(N0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((job) view).setText(ig4Var.d);
                        break;
                    case 7:
                        ((lg4) view).e(ig4Var.m, z2);
                        break;
                    case 8:
                        ag4 ag4Var = (ag4) view;
                        if (ag4Var.c != z2) {
                            ag4Var.c = z2;
                            ag4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        gg4 gg4Var = (gg4) view;
                        rg4Var.J = gg4Var;
                        gg4Var.e(hn.cloneSpans(rg4Var.x, -1, gg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        rg4Var.J.d(rg4Var.getUserConfig().p() ? rg4Var.F : -1, false);
                        rg4Var.J.setText(nd6.M0(2131750550, null));
                        break;
                    case 10:
                        l68 l68Var = (l68) view;
                        l68Var.setCloseAsLock(!rg4Var.getUserConfig().p());
                        l68Var.a(rg4Var.getUserConfig().p() ? rg4Var.F : -1, false);
                        l68Var.setOnColorClick(new ox1(this, l68Var, (byte) 22));
                        break;
                    case 11:
                        hg4 hg4Var = (hg4) view;
                        rg4Var.K = hg4Var;
                        hg4Var.setText(ig4Var.d);
                        sj sjVar = hg4Var.r;
                        sjVar.setText(ig4Var.e);
                        sjVar.setOnClickListener(ig4Var.c);
                        break;
                }
                return;
            }
            yf4 yf4Var = (yf4) view;
            boolean z4 = ig4Var.l;
            ImageView imageView = yf4Var.a;
            TextView textView = yf4Var.b;
            asb.s(imageView, z4 ? brb.q7 : brb.o6, null, PorterDuff.Mode.MULTIPLY);
            asb.X(textView, z4 ? brb.p7 : brb.q6, null);
            int i6 = ig4Var.k;
            String str3 = ig4Var.d;
            ImageView imageView2 = yf4Var.a;
            int i7 = nd6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (nd6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = hm.L(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = hm.L(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = yf4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                yf4Var.e = Boolean.valueOf(z);
                if (yf4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? hm.L(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(r53.h).start();
                } else {
                    textView.setTranslationX(z ? hm.L(i7 * (-7)) : 0.0f);
                }
            }
            yf4Var.d = z2;
            yf4Var.setWillNotDraw(!z2);
            yf4Var.c = i6;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        int i2;
        View view;
        int i3;
        int i4;
        int i5;
        wqb wqbVar2;
        wqb wqbVar3;
        int i6 = 24;
        Context context = this.d;
        rg4 rg4Var = this.e;
        switch (i) {
            case 0:
                view = new fh5(context, 22);
                break;
            case 1:
                xdc xdcVar = new xdc(context, 6, 0, false);
                xdcVar.setSelfAsSavedMessages(true);
                view = xdcVar;
                break;
            case 2:
                rpa rpaVar = (rpa) rg4Var.fragmentView;
                String M0 = nd6.M0(2131750665, null);
                wqbVar = ((e) rg4Var).resourceProvider;
                mg4 mg4Var = new mg4(this.d, rpaVar, M0, false, 12, wqbVar);
                rg4Var.L = mg4Var;
                mg4Var.r = false;
                mg4Var.s = true;
                uu3 uu3Var = mg4Var.b;
                uu3Var.getEditText().setEmojiColor(Integer.valueOf(rg4Var.getThemedColor(brb.Fi)));
                uu3Var.setEmojiViewCacheType(25);
                uu3Var.setText(rg4Var.x);
                i2 = ((e) rg4Var).currentAccount;
                wm.r(i2, rg4Var.y);
                gv3 editText = uu3Var.getEditText();
                editText.addTextChangedListener(new gj());
                editText.addTextChangedListener(new b7(this, (byte) 24));
                editText.setPadding(hm.L(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                uu3Var.getEditText().setImeOptions(268435462);
                view = mg4Var;
                break;
            case 3:
                view = new kfa(context, (mk9) null);
                break;
            case 4:
                yf4 yf4Var = new yf4(context);
                yf4Var.d = true;
                yf4Var.e = null;
                ImageView imageView = new ImageView(context);
                yf4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                yf4Var.addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                yf4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                if (nd6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(nd6.a0 ? 5 : 3);
                boolean z = nd6.a0;
                yf4Var.addView(textView, dve.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = yf4Var;
                break;
            case 5:
                zd zdVar = new zd(context, (byte) 22);
                t49 t49Var = new t49(context);
                zdVar.b = t49Var;
                t49Var.f(R.raw.filter_new, 100, 100, null);
                t49Var.setScaleType(ImageView.ScaleType.CENTER);
                t49Var.d();
                zdVar.addView(t49Var, dve.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                t49Var.setOnClickListener(new jg3(zdVar, (byte) 14));
                view = zdVar;
                break;
            case 6:
            default:
                view = new job(context);
                break;
            case 7:
                i4 = ((e) rg4Var).currentAccount;
                view = new ng4(this, this.d, rg4Var, i4, rg4Var.r.a);
                break;
            case 8:
                view = new ag4(context);
                break;
            case 9:
                view = new gg4(rg4Var, context);
                break;
            case 10:
                Activity parentActivity = rg4Var.getParentActivity();
                i5 = ((e) rg4Var).currentAccount;
                wqbVar2 = ((e) rg4Var).resourceProvider;
                view = new l68(2, i5, wqbVar2, parentActivity);
                break;
            case 11:
                wqbVar3 = ((e) rg4Var).resourceProvider;
                view = new hg4(context, wqbVar3);
                break;
        }
        return new e99(view);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        gg4 gg4Var = (gg4) xa9Var.a;
        rg4 rg4Var = this.e;
        gg4Var.e(hn.cloneSpans(rg4Var.x, -1, rg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // aa9
    public final void z(xa9 xa9Var) {
        if (xa9Var.f == 2) {
            xu3 xu3Var = (xu3) xa9Var.a;
            xu3Var.b.k(true);
            xu3Var.b.d();
        }
    }
}
