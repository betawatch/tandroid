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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class do4 extends oa {
    public final Context d;
    public final /* synthetic */ go4 e;

    public do4(go4 go4Var, Context context) {
        this.e = go4Var;
        this.d = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // zo9
    public final int b() {
        return this.e.T.size();
    }

    @Override // zo9
    public final int d(int i) {
        yn4 yn4Var = (yn4) this.e.T.get(i);
        if (yn4Var == null) {
            return 3;
        }
        return yn4Var.a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String M0;
        int i2;
        go4 go4Var = this.e;
        ArrayList arrayList = go4Var.T;
        yn4 yn4Var = (yn4) arrayList.get(i);
        if (yn4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((yn4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = vp9Var.f;
            View view = vp9Var.a;
            if (i4 == 0) {
                xr5 xr5Var = (xr5) view;
                boolean z3 = yn4Var.f;
                String str = yn4Var.d;
                if (z3) {
                    xr5Var.setText(go4.M0(0, str, false));
                    return;
                } else {
                    xr5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                ewc ewcVar = (ewc) view;
                String str2 = yn4Var.i;
                if (str2 != null) {
                    ewcVar.d(str2, yn4Var.d, null, z2);
                    return;
                }
                long j = yn4Var.h;
                if (j > 0) {
                    TLRPC.User a2 = go4Var.getMessagesController().a2(Long.valueOf(j));
                    if (a2 != null) {
                        ewcVar.d(a2, null, a2.bot ? xo6.M0(2131753111, null) : a2.contact ? xo6.M0(2131750715, null) : xo6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = go4Var.getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    if (hh2.Y(N0)) {
                        M0 = xo6.M0(2131751913, null);
                    } else if (N0.participants_count != 0) {
                        boolean V = hh2.V(N0);
                        int i5 = N0.participants_count;
                        M0 = V ? xo6.H(',', "Subscribers", i5) : xo6.H(',', "Members", i5);
                    } else {
                        M0 = !hh2.t0(N0) ? (!hh2.T(N0) || N0.megagroup) ? xo6.M0(2131748277, null) : xo6.M0(2131752258, null) : (!hh2.T(N0) || N0.megagroup) ? xo6.M0(2131748274, null) : xo6.M0(2131752247, null);
                    }
                    ewcVar.d(N0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((s5c) view).setText(yn4Var.d);
                        break;
                    case 7:
                        ((ao4) view).e(yn4Var.m, z2);
                        break;
                    case 8:
                        pn4 pn4Var = (pn4) view;
                        if (pn4Var.c != z2) {
                            pn4Var.c = z2;
                            pn4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        wn4 wn4Var = (wn4) view;
                        go4Var.M = wn4Var;
                        wn4Var.e(co.cloneSpans(go4Var.x, -1, wn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        go4Var.M.d(go4Var.getUserConfig().p() ? go4Var.I : -1, false);
                        go4Var.M.setText(xo6.M0(2131750540, null));
                        break;
                    case 10:
                        zk8 zk8Var = (zk8) view;
                        zk8Var.setCloseAsLock(!go4Var.getUserConfig().p());
                        zk8Var.a(go4Var.getUserConfig().p() ? go4Var.I : -1, false);
                        zk8Var.setOnColorClick(new ww1(this, zk8Var, (byte) 24));
                        break;
                    case 11:
                        xn4 xn4Var = (xn4) view;
                        go4Var.N = xn4Var;
                        xn4Var.setText(yn4Var.d);
                        nk nkVar = xn4Var.r;
                        nkVar.setText(yn4Var.e);
                        nkVar.setOnClickListener(yn4Var.c);
                        break;
                }
                return;
            }
            nn4 nn4Var = (nn4) view;
            boolean z4 = yn4Var.l;
            ImageView imageView = nn4Var.a;
            TextView textView = nn4Var.b;
            n9c.s(imageView, z4 ? l8c.k7 : l8c.i6, null, PorterDuff.Mode.MULTIPLY);
            n9c.X(textView, z4 ? l8c.j7 : l8c.k6, null);
            int i6 = yn4Var.k;
            String str3 = yn4Var.d;
            ImageView imageView2 = nn4Var.a;
            int i7 = xo6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (xo6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = cn.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = cn.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = nn4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                nn4Var.e = Boolean.valueOf(z);
                if (nn4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? cn.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(m93.h).start();
                } else {
                    textView.setTranslationX(z ? cn.M(i7 * (-7)) : 0.0f);
                }
            }
            nn4Var.d = z2;
            nn4Var.setWillNotDraw(!z2);
            nn4Var.c = i6;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        h8c h8cVar2;
        h8c h8cVar3;
        Context context = this.d;
        go4 go4Var = this.e;
        switch (i) {
            case 0:
                view2 = new xr5(context, 22);
                view = view2;
                break;
            case 1:
                ewc ewcVar = new ewc(context, 6, 0, false);
                ewcVar.setSelfAsSavedMessages(true);
                view = ewcVar;
                break;
            case 2:
                i6b i6bVar = (i6b) go4Var.fragmentView;
                String M0 = xo6.M0(2131750655, null);
                h8cVar = ((e) go4Var).resourceProvider;
                bo4 bo4Var = new bo4(this.d, i6bVar, M0, false, 12, h8cVar);
                go4Var.O = bo4Var;
                bo4Var.r = false;
                bo4Var.s = true;
                h04 h04Var = bo4Var.b;
                h04Var.getEditText().setEmojiColor(Integer.valueOf(go4Var.getThemedColor(l8c.xi)));
                h04Var.setEmojiViewCacheType(25);
                h04Var.setText(go4Var.x);
                i2 = ((e) go4Var).currentAccount;
                rn.r(i2, go4Var.y);
                t04 editText = h04Var.getEditText();
                editText.addTextChangedListener(new bk());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(cn.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                h04Var.getEditText().setImeOptions(268435462);
                view = bo4Var;
                break;
            case 3:
                view = new qva(context, (dg9) null);
                break;
            case 4:
                nn4 nn4Var = new nn4(context);
                nn4Var.d = true;
                nn4Var.e = null;
                ImageView imageView = new ImageView(context);
                nn4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                nn4Var.addView(imageView, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                nn4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (xo6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(xo6.a0 ? 5 : 3);
                boolean z = xo6.a0;
                nn4Var.addView(textView, mgf.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = nn4Var;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                yj9 yj9Var = new yj9(context);
                meVar.b = yj9Var;
                yj9Var.f(R.raw.filter_new, 100, 100, null);
                yj9Var.setScaleType(ImageView.ScaleType.CENTER);
                yj9Var.d();
                meVar.addView(yj9Var, mgf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                yj9Var.setOnClickListener(new xk3(meVar, (byte) 15));
                view2 = meVar;
                view = view2;
                break;
            case 6:
            default:
                view = new s5c(context);
                break;
            case 7:
                i4 = ((e) go4Var).currentAccount;
                view = new co4(this, this.d, go4Var, i4, go4Var.r.a);
                break;
            case 8:
                view = new pn4(context);
                break;
            case 9:
                view = new wn4(go4Var, context);
                break;
            case 10:
                Activity parentActivity = go4Var.getParentActivity();
                i5 = ((e) go4Var).currentAccount;
                h8cVar2 = ((e) go4Var).resourceProvider;
                view = new zk8(2, i5, h8cVar2, parentActivity);
                break;
            case 11:
                h8cVar3 = ((e) go4Var).resourceProvider;
                view = new xn4(context, h8cVar3);
                break;
        }
        return new eo9(view);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        wn4 wn4Var = (wn4) vp9Var.a;
        go4 go4Var = this.e;
        wn4Var.e(co.cloneSpans(go4Var.x, -1, go4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            k04 k04Var = (k04) vp9Var.a;
            k04Var.b.m(true);
            k04Var.b.l();
        }
    }
}
