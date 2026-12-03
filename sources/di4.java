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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class di4 extends la {
    public final Context d;
    public final /* synthetic */ gi4 e;

    public di4(gi4 gi4Var, Context context) {
        this.e = gi4Var;
        this.d = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // rc9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // rc9
    public final int d(int i) {
        wh4 wh4Var = (wh4) this.e.Q.get(i);
        if (wh4Var == null) {
            return 3;
        }
        return wh4Var.a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        String M0;
        int i2;
        gi4 gi4Var = this.e;
        ArrayList arrayList = gi4Var.Q;
        wh4 wh4Var = (wh4) arrayList.get(i);
        if (wh4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((wh4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = od9Var.f;
            View view = od9Var.a;
            if (i4 == 0) {
                fj5 fj5Var = (fj5) view;
                boolean z3 = wh4Var.f;
                String str = wh4Var.d;
                if (z3) {
                    fj5Var.setText(gi4.E0(0, str, false));
                    return;
                } else {
                    fj5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                ugc ugcVar = (ugc) view;
                String str2 = wh4Var.i;
                if (str2 != null) {
                    ugcVar.d(str2, wh4Var.d, null, z2);
                    return;
                }
                long j = wh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = gi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        ugcVar.d(X1, null, X1.bot ? of6.M0(2131753141, null) : X1.contact ? of6.M0(2131750749, null) : of6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = gi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ne2.Y(M02)) {
                        M0 = of6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = ne2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? of6.H(',', "Subscribers", i5) : of6.H(',', "Members", i5);
                    } else {
                        M0 = !ne2.t0(M02) ? (!ne2.T(M02) || M02.megagroup) ? of6.M0(2131748384, null) : of6.M0(2131752291, null) : (!ne2.T(M02) || M02.megagroup) ? of6.M0(2131748381, null) : of6.M0(2131752280, null);
                    }
                    ugcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((frb) view).setText(wh4Var.d);
                        break;
                    case 7:
                        ((ai4) view).e(wh4Var.m, z2);
                        break;
                    case 8:
                        nh4 nh4Var = (nh4) view;
                        if (nh4Var.c != z2) {
                            nh4Var.c = z2;
                            nh4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        uh4 uh4Var = (uh4) view;
                        gi4Var.J = uh4Var;
                        uh4Var.e(om.cloneSpans(gi4Var.x, -1, uh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        gi4Var.J.d(gi4Var.getUserConfig().p() ? gi4Var.F : -1, false);
                        gi4Var.J.setText(of6.M0(2131750574, null));
                        break;
                    case 10:
                        c98 c98Var = (c98) view;
                        c98Var.setCloseAsLock(!gi4Var.getUserConfig().p());
                        c98Var.a(gi4Var.getUserConfig().p() ? gi4Var.F : -1, false);
                        c98Var.setOnColorClick(new ty1(this, c98Var, (byte) 21));
                        break;
                    case 11:
                        vh4 vh4Var = (vh4) view;
                        gi4Var.K = vh4Var;
                        vh4Var.setText(wh4Var.d);
                        zi ziVar = vh4Var.r;
                        ziVar.setText(wh4Var.e);
                        ziVar.setOnClickListener(wh4Var.c);
                        break;
                }
                return;
            }
            lh4 lh4Var = (lh4) view;
            boolean z4 = wh4Var.l;
            ImageView imageView = lh4Var.a;
            TextView textView = lh4Var.b;
            uub.s(imageView, z4 ? wtb.q7 : wtb.o6, null, PorterDuff.Mode.MULTIPLY);
            uub.X(textView, z4 ? wtb.p7 : wtb.q6, null);
            int i6 = wh4Var.k;
            String str3 = wh4Var.d;
            ImageView imageView2 = lh4Var.a;
            int i7 = of6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (of6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = ol.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = ol.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = lh4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                lh4Var.e = Boolean.valueOf(z);
                if (lh4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? ol.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(j63.h).start();
                } else {
                    textView.setTranslationX(z ? ol.M(i7 * (-7)) : 0.0f);
                }
            }
            lh4Var.d = z2;
            lh4Var.setWillNotDraw(!z2);
            lh4Var.c = i6;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        rtb rtbVar2;
        rtb rtbVar3;
        Context context = this.d;
        gi4 gi4Var = this.e;
        switch (i) {
            case 0:
                view2 = new fj5(context, 22);
                view = view2;
                break;
            case 1:
                ugc ugcVar = new ugc(context, 6, 0, false);
                ugcVar.setSelfAsSavedMessages(true);
                view = ugcVar;
                break;
            case 2:
                osa osaVar = (osa) gi4Var.fragmentView;
                String M0 = of6.M0(2131750689, null);
                rtbVar = ((e) gi4Var).resourceProvider;
                bi4 bi4Var = new bi4(this.d, osaVar, M0, false, 12, rtbVar);
                gi4Var.L = bi4Var;
                bi4Var.r = false;
                bi4Var.s = true;
                nv3 nv3Var = bi4Var.b;
                nv3Var.getEditText().setEmojiColor(Integer.valueOf(gi4Var.getThemedColor(wtb.Fi)));
                nv3Var.setEmojiViewCacheType(25);
                nv3Var.setText(gi4Var.x);
                i2 = ((e) gi4Var).currentAccount;
                dm.r(i2, gi4Var.y);
                zv3 editText = nv3Var.getEditText();
                editText.addTextChangedListener(new ni());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(ol.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                nv3Var.getEditText().setImeOptions(268435462);
                view = bi4Var;
                break;
            case 3:
                view = new eia(context, (cn9) null);
                break;
            case 4:
                lh4 lh4Var = new lh4(context);
                lh4Var.d = true;
                lh4Var.e = null;
                ImageView imageView = new ImageView(context);
                lh4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                lh4Var.addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                lh4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (of6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(of6.a0 ? 5 : 3);
                boolean z = of6.a0;
                lh4Var.addView(textView, sye.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = lh4Var;
                break;
            case 5:
                gd gdVar = new gd(context, (byte) 22);
                n79 n79Var = new n79(context);
                gdVar.b = n79Var;
                n79Var.f(R.raw.filter_new, 100, 100, null);
                n79Var.setScaleType(ImageView.ScaleType.CENTER);
                n79Var.d();
                gdVar.addView(n79Var, sye.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                n79Var.setOnClickListener(new kj3(gdVar, (byte) 13));
                view2 = gdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new frb(context);
                break;
            case 7:
                i4 = ((e) gi4Var).currentAccount;
                view = new ci4(this, this.d, gi4Var, i4, gi4Var.r.a);
                break;
            case 8:
                view = new nh4(context);
                break;
            case 9:
                view = new uh4(gi4Var, context);
                break;
            case 10:
                Activity parentActivity = gi4Var.getParentActivity();
                i5 = ((e) gi4Var).currentAccount;
                rtbVar2 = ((e) gi4Var).resourceProvider;
                view = new c98(2, i5, rtbVar2, parentActivity);
                break;
            case 11:
                rtbVar3 = ((e) gi4Var).resourceProvider;
                view = new vh4(context, rtbVar3);
                break;
        }
        return new vb9(view);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        uh4 uh4Var = (uh4) od9Var.a;
        gi4 gi4Var = this.e;
        uh4Var.e(om.cloneSpans(gi4Var.x, -1, gi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // rc9
    public final void z(od9 od9Var) {
        if (od9Var.f == 2) {
            qv3 qv3Var = (qv3) od9Var.a;
            qv3Var.b.m(true);
            qv3Var.b.l();
        }
    }
}
