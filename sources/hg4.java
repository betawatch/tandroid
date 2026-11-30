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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hg4 extends ka {
    public final Context d;
    public final /* synthetic */ kg4 e;

    public hg4(kg4 kg4Var, Context context) {
        this.e = kg4Var;
        this.d = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // r99
    public final int b() {
        return this.e.Q.size();
    }

    @Override // r99
    public final int d(int i) {
        bg4 bg4Var = (bg4) this.e.Q.get(i);
        if (bg4Var == null) {
            return 3;
        }
        return bg4Var.a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String M0;
        int i2;
        kg4 kg4Var = this.e;
        ArrayList arrayList = kg4Var.Q;
        bg4 bg4Var = (bg4) arrayList.get(i);
        if (bg4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((bg4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = na9Var.f;
            View view = na9Var.a;
            if (i4 == 0) {
                kg5 kg5Var = (kg5) view;
                boolean z3 = bg4Var.f;
                String str = bg4Var.d;
                if (z3) {
                    kg5Var.setText(kg4.D0(0, str, false));
                    return;
                } else {
                    kg5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                mdc mdcVar = (mdc) view;
                String str2 = bg4Var.i;
                if (str2 != null) {
                    mdcVar.d(str2, bg4Var.d, null, z2);
                    return;
                }
                long j = bg4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = kg4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        mdcVar.d(X1, null, X1.bot ? sc6.M0(2131753141, null) : X1.contact ? sc6.M0(2131750749, null) : sc6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = kg4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (fd2.Y(M02)) {
                        M0 = sc6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = fd2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? sc6.H(',', "Subscribers", i5) : sc6.H(',', "Members", i5);
                    } else {
                        M0 = !fd2.t0(M02) ? (!fd2.T(M02) || M02.megagroup) ? sc6.M0(2131748387, null) : sc6.M0(2131752291, null) : (!fd2.T(M02) || M02.megagroup) ? sc6.M0(2131748384, null) : sc6.M0(2131752280, null);
                    }
                    mdcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((xnb) view).setText(bg4Var.d);
                        break;
                    case 7:
                        ((eg4) view).e(bg4Var.m, z2);
                        break;
                    case 8:
                        tf4 tf4Var = (tf4) view;
                        if (tf4Var.c != z2) {
                            tf4Var.c = z2;
                            tf4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        zf4 zf4Var = (zf4) view;
                        kg4Var.J = zf4Var;
                        zf4Var.e(gm.cloneSpans(kg4Var.x, -1, zf4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        kg4Var.J.d(kg4Var.getUserConfig().p() ? kg4Var.F : -1, false);
                        kg4Var.J.setText(sc6.M0(2131750574, null));
                        break;
                    case 10:
                        c68 c68Var = (c68) view;
                        c68Var.setCloseAsLock(!kg4Var.getUserConfig().p());
                        c68Var.a(kg4Var.getUserConfig().p() ? kg4Var.F : -1, false);
                        c68Var.setOnColorClick(new ux1(this, c68Var, (byte) 21));
                        break;
                    case 11:
                        ag4 ag4Var = (ag4) view;
                        kg4Var.K = ag4Var;
                        ag4Var.setText(bg4Var.d);
                        ri riVar = ag4Var.r;
                        riVar.setText(bg4Var.e);
                        riVar.setOnClickListener(bg4Var.c);
                        break;
                }
                return;
            }
            rf4 rf4Var = (rf4) view;
            boolean z4 = bg4Var.l;
            ImageView imageView = rf4Var.a;
            TextView textView = rf4Var.b;
            nrb.s(imageView, z4 ? pqb.q7 : pqb.o6, null, PorterDuff.Mode.MULTIPLY);
            nrb.X(textView, z4 ? pqb.p7 : pqb.q6, null);
            int i6 = bg4Var.k;
            String str3 = bg4Var.d;
            ImageView imageView2 = rf4Var.a;
            int i7 = sc6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (sc6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = rf4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                rf4Var.e = Boolean.valueOf(z);
                if (rf4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? gl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(t43.h).start();
                } else {
                    textView.setTranslationX(z ? gl.M(i7 * (-7)) : 0.0f);
                }
            }
            rf4Var.d = z2;
            rf4Var.setWillNotDraw(!z2);
            rf4Var.c = i6;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        kqb kqbVar2;
        kqb kqbVar3;
        Context context = this.d;
        kg4 kg4Var = this.e;
        switch (i) {
            case 0:
                view2 = new kg5(context, 22);
                view = view2;
                break;
            case 1:
                mdc mdcVar = new mdc(context, 6, 0, false);
                mdcVar.setSelfAsSavedMessages(true);
                view = mdcVar;
                break;
            case 2:
                jpa jpaVar = (jpa) kg4Var.fragmentView;
                String M0 = sc6.M0(2131750689, null);
                kqbVar = ((e) kg4Var).resourceProvider;
                fg4 fg4Var = new fg4(this.d, jpaVar, M0, false, 12, kqbVar);
                kg4Var.L = fg4Var;
                fg4Var.r = false;
                fg4Var.s = true;
                vt3 vt3Var = fg4Var.b;
                vt3Var.getEditText().setEmojiColor(Integer.valueOf(kg4Var.getThemedColor(pqb.Fi)));
                vt3Var.setEmojiViewCacheType(25);
                vt3Var.setText(kg4Var.x);
                i2 = ((e) kg4Var).currentAccount;
                vl.r(i2, kg4Var.y);
                hu3 editText = vt3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                vt3Var.getEditText().setImeOptions(268435462);
                view = fg4Var;
                break;
            case 3:
                view = new efa(context, (ck9) null);
                break;
            case 4:
                rf4 rf4Var = new rf4(context);
                rf4Var.d = true;
                rf4Var.e = null;
                ImageView imageView = new ImageView(context);
                rf4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                rf4Var.addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                rf4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (sc6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(sc6.a0 ? 5 : 3);
                boolean z = sc6.a0;
                rf4Var.addView(textView, que.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = rf4Var;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                m49 m49Var = new m49(context);
                ycVar.b = m49Var;
                m49Var.f(R.raw.filter_new, 100, 100, null);
                m49Var.setScaleType(ImageView.ScaleType.CENTER);
                m49Var.d();
                ycVar.addView(m49Var, que.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                m49Var.setOnClickListener(new vh3(ycVar, (byte) 13));
                view2 = ycVar;
                view = view2;
                break;
            case 6:
            default:
                view = new xnb(context);
                break;
            case 7:
                i4 = ((e) kg4Var).currentAccount;
                view = new gg4(this, this.d, kg4Var, i4, kg4Var.r.a);
                break;
            case 8:
                view = new tf4(context);
                break;
            case 9:
                view = new zf4(kg4Var, context);
                break;
            case 10:
                Activity parentActivity = kg4Var.getParentActivity();
                i5 = ((e) kg4Var).currentAccount;
                kqbVar2 = ((e) kg4Var).resourceProvider;
                view = new c68(2, i5, kqbVar2, parentActivity);
                break;
            case 11:
                kqbVar3 = ((e) kg4Var).resourceProvider;
                view = new ag4(context, kqbVar3);
                break;
        }
        return new v89(view);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        zf4 zf4Var = (zf4) na9Var.a;
        kg4 kg4Var = this.e;
        zf4Var.e(gm.cloneSpans(kg4Var.x, -1, kg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // r99
    public final void z(na9 na9Var) {
        if (na9Var.f == 2) {
            yt3 yt3Var = (yt3) na9Var.a;
            yt3Var.b.k(true);
            yt3Var.b.d();
        }
    }
}
