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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ei4 extends la {
    public final Context d;
    public final /* synthetic */ hi4 e;

    public ei4(hi4 hi4Var, Context context) {
        this.e = hi4Var;
        this.d = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // sc9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // sc9
    public final int d(int i) {
        xh4 xh4Var = (xh4) this.e.Q.get(i);
        if (xh4Var == null) {
            return 3;
        }
        return xh4Var.a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String M0;
        int i2;
        hi4 hi4Var = this.e;
        ArrayList arrayList = hi4Var.Q;
        xh4 xh4Var = (xh4) arrayList.get(i);
        if (xh4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((xh4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = pd9Var.f;
            View view = pd9Var.a;
            if (i4 == 0) {
                hj5 hj5Var = (hj5) view;
                boolean z3 = xh4Var.f;
                String str = xh4Var.d;
                if (z3) {
                    hj5Var.setText(hi4.E0(0, str, false));
                    return;
                } else {
                    hj5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                vgc vgcVar = (vgc) view;
                String str2 = xh4Var.i;
                if (str2 != null) {
                    vgcVar.d(str2, xh4Var.d, null, z2);
                    return;
                }
                long j = xh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = hi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        vgcVar.d(X1, null, X1.bot ? qf6.M0(2131753141, null) : X1.contact ? qf6.M0(2131750749, null) : qf6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = hi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (oe2.Y(M02)) {
                        M0 = qf6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = oe2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? qf6.H(',', "Subscribers", i5) : qf6.H(',', "Members", i5);
                    } else {
                        M0 = !oe2.t0(M02) ? (!oe2.T(M02) || M02.megagroup) ? qf6.M0(2131748384, null) : qf6.M0(2131752291, null) : (!oe2.T(M02) || M02.megagroup) ? qf6.M0(2131748381, null) : qf6.M0(2131752280, null);
                    }
                    vgcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((grb) view).setText(xh4Var.d);
                        break;
                    case 7:
                        ((bi4) view).e(xh4Var.m, z2);
                        break;
                    case 8:
                        oh4 oh4Var = (oh4) view;
                        if (oh4Var.c != z2) {
                            oh4Var.c = z2;
                            oh4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        vh4 vh4Var = (vh4) view;
                        hi4Var.J = vh4Var;
                        vh4Var.e(pm.cloneSpans(hi4Var.x, -1, vh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        hi4Var.J.d(hi4Var.getUserConfig().p() ? hi4Var.F : -1, false);
                        hi4Var.J.setText(qf6.M0(2131750574, null));
                        break;
                    case 10:
                        d98 d98Var = (d98) view;
                        d98Var.setCloseAsLock(!hi4Var.getUserConfig().p());
                        d98Var.a(hi4Var.getUserConfig().p() ? hi4Var.F : -1, false);
                        d98Var.setOnColorClick(new uy1(this, d98Var, (byte) 21));
                        break;
                    case 11:
                        wh4 wh4Var = (wh4) view;
                        hi4Var.K = wh4Var;
                        wh4Var.setText(xh4Var.d);
                        aj ajVar = wh4Var.r;
                        ajVar.setText(xh4Var.e);
                        ajVar.setOnClickListener(xh4Var.c);
                        break;
                }
                return;
            }
            mh4 mh4Var = (mh4) view;
            boolean z4 = xh4Var.l;
            ImageView imageView = mh4Var.a;
            TextView textView = mh4Var.b;
            uub.s(imageView, z4 ? wtb.q7 : wtb.o6, null, PorterDuff.Mode.MULTIPLY);
            uub.X(textView, z4 ? wtb.p7 : wtb.q6, null);
            int i6 = xh4Var.k;
            String str3 = xh4Var.d;
            ImageView imageView2 = mh4Var.a;
            int i7 = qf6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (qf6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = pl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = pl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = mh4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                mh4Var.e = Boolean.valueOf(z);
                if (mh4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? pl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(k63.h).start();
                } else {
                    textView.setTranslationX(z ? pl.M(i7 * (-7)) : 0.0f);
                }
            }
            mh4Var.d = z2;
            mh4Var.setWillNotDraw(!z2);
            mh4Var.c = i6;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        stb stbVar2;
        stb stbVar3;
        Context context = this.d;
        hi4 hi4Var = this.e;
        switch (i) {
            case 0:
                view2 = new hj5(context, 22);
                view = view2;
                break;
            case 1:
                vgc vgcVar = new vgc(context, 6, 0, false);
                vgcVar.setSelfAsSavedMessages(true);
                view = vgcVar;
                break;
            case 2:
                psa psaVar = (psa) hi4Var.fragmentView;
                String M0 = qf6.M0(2131750689, null);
                stbVar = ((e) hi4Var).resourceProvider;
                ci4 ci4Var = new ci4(this.d, psaVar, M0, false, 12, stbVar);
                hi4Var.L = ci4Var;
                ci4Var.r = false;
                ci4Var.s = true;
                ov3 ov3Var = ci4Var.b;
                ov3Var.getEditText().setEmojiColor(Integer.valueOf(hi4Var.getThemedColor(wtb.Fi)));
                ov3Var.setEmojiViewCacheType(25);
                ov3Var.setText(hi4Var.x);
                i2 = ((e) hi4Var).currentAccount;
                em.r(i2, hi4Var.y);
                aw3 editText = ov3Var.getEditText();
                editText.addTextChangedListener(new oi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(pl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                ov3Var.getEditText().setImeOptions(268435462);
                view = ci4Var;
                break;
            case 3:
                view = new fia(context, (ep9) null);
                break;
            case 4:
                mh4 mh4Var = new mh4(context);
                mh4Var.d = true;
                mh4Var.e = null;
                ImageView imageView = new ImageView(context);
                mh4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                mh4Var.addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                mh4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (qf6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(qf6.a0 ? 5 : 3);
                boolean z = qf6.a0;
                mh4Var.addView(textView, sye.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = mh4Var;
                break;
            case 5:
                hd hdVar = new hd(context, (byte) 22);
                o79 o79Var = new o79(context);
                hdVar.b = o79Var;
                o79Var.f(R.raw.filter_new, 100, 100, null);
                o79Var.setScaleType(ImageView.ScaleType.CENTER);
                o79Var.d();
                hdVar.addView(o79Var, sye.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                o79Var.setOnClickListener(new lj3(hdVar, (byte) 13));
                view2 = hdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new grb(context);
                break;
            case 7:
                i4 = ((e) hi4Var).currentAccount;
                view = new di4(this, this.d, hi4Var, i4, hi4Var.r.a);
                break;
            case 8:
                view = new oh4(context);
                break;
            case 9:
                view = new vh4(hi4Var, context);
                break;
            case 10:
                Activity parentActivity = hi4Var.getParentActivity();
                i5 = ((e) hi4Var).currentAccount;
                stbVar2 = ((e) hi4Var).resourceProvider;
                view = new d98(2, i5, stbVar2, parentActivity);
                break;
            case 11:
                stbVar3 = ((e) hi4Var).resourceProvider;
                view = new wh4(context, stbVar3);
                break;
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        vh4 vh4Var = (vh4) pd9Var.a;
        hi4 hi4Var = this.e;
        vh4Var.e(pm.cloneSpans(hi4Var.x, -1, hi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            rv3 rv3Var = (rv3) pd9Var.a;
            rv3Var.b.m(true);
            rv3Var.b.l();
        }
    }
}
