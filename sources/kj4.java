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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kj4 extends oa {
    public final Context d;
    public final /* synthetic */ nj4 e;

    public kj4(nj4 nj4Var, Context context) {
        this.e = nj4Var;
        this.d = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // lg9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // lg9
    public final int d(int i) {
        ej4 ej4Var = (ej4) this.e.Q.get(i);
        if (ej4Var == null) {
            return 3;
        }
        return ej4Var.a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String M0;
        int i2;
        nj4 nj4Var = this.e;
        ArrayList arrayList = nj4Var.Q;
        ej4 ej4Var = (ej4) arrayList.get(i);
        if (ej4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((ej4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = hh9Var.f;
            View view = hh9Var.a;
            if (i4 == 0) {
                yl5 yl5Var = (yl5) view;
                boolean z3 = ej4Var.f;
                String str = ej4Var.d;
                if (z3) {
                    yl5Var.setText(nj4.F0(0, str, false));
                    return;
                } else {
                    yl5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                elc elcVar = (elc) view;
                String str2 = ej4Var.i;
                if (str2 != null) {
                    elcVar.d(str2, ej4Var.d, null, z2);
                    return;
                }
                long j = ej4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = nj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        elcVar.d(X1, null, X1.bot ? ki6.M0(2131753143, null) : X1.contact ? ki6.M0(2131750751, null) : ki6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = nj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (bf2.Y(M02)) {
                        M0 = ki6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = bf2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? ki6.H(',', "Subscribers", i5) : ki6.H(',', "Members", i5);
                    } else {
                        M0 = !bf2.t0(M02) ? (!bf2.T(M02) || M02.megagroup) ? ki6.M0(2131748359, null) : ki6.M0(2131752293, null) : (!bf2.T(M02) || M02.megagroup) ? ki6.M0(2131748356, null) : ki6.M0(2131752282, null);
                    }
                    elcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((qvb) view).setText(ej4Var.d);
                        break;
                    case 7:
                        ((hj4) view).e(ej4Var.m, z2);
                        break;
                    case 8:
                        wi4 wi4Var = (wi4) view;
                        if (wi4Var.c != z2) {
                            wi4Var.c = z2;
                            wi4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        cj4 cj4Var = (cj4) view;
                        nj4Var.J = cj4Var;
                        cj4Var.e(bn.cloneSpans(nj4Var.x, -1, cj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        nj4Var.J.d(nj4Var.getUserConfig().p() ? nj4Var.F : -1, false);
                        nj4Var.J.setText(ki6.M0(2131750576, null));
                        break;
                    case 10:
                        wc8 wc8Var = (wc8) view;
                        wc8Var.setCloseAsLock(!nj4Var.getUserConfig().p());
                        wc8Var.a(nj4Var.getUserConfig().p() ? nj4Var.F : -1, false);
                        wc8Var.setOnColorClick(new ux1(this, wc8Var, (byte) 22));
                        break;
                    case 11:
                        dj4 dj4Var = (dj4) view;
                        nj4Var.K = dj4Var;
                        dj4Var.setText(ej4Var.d);
                        mj mjVar = dj4Var.r;
                        mjVar.setText(ej4Var.e);
                        mjVar.setOnClickListener(ej4Var.c);
                        break;
                }
                return;
            }
            ui4 ui4Var = (ui4) view;
            boolean z4 = ej4Var.l;
            ImageView imageView = ui4Var.a;
            TextView textView = ui4Var.b;
            izb.s(imageView, z4 ? gyb.k7 : gyb.i6, null, PorterDuff.Mode.MULTIPLY);
            izb.X(textView, z4 ? gyb.j7 : gyb.k6, null);
            int i6 = ej4Var.k;
            String str3 = ej4Var.d;
            ImageView imageView2 = ui4Var.a;
            int i7 = ki6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ki6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ui4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ui4Var.e = Boolean.valueOf(z);
                if (ui4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(f73.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            ui4Var.d = z2;
            ui4Var.setWillNotDraw(!z2);
            ui4Var.c = i6;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        cyb cybVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        cyb cybVar2;
        cyb cybVar3;
        Context context = this.d;
        nj4 nj4Var = this.e;
        switch (i) {
            case 0:
                view2 = new yl5(context, 22);
                view = view2;
                break;
            case 1:
                elc elcVar = new elc(context, 6, 0, false);
                elcVar.setSelfAsSavedMessages(true);
                view = elcVar;
                break;
            case 2:
                pwa pwaVar = (pwa) nj4Var.fragmentView;
                String M0 = ki6.M0(2131750691, null);
                cybVar = ((e) nj4Var).resourceProvider;
                ij4 ij4Var = new ij4(this.d, pwaVar, M0, false, 12, cybVar);
                nj4Var.L = ij4Var;
                ij4Var.r = false;
                ij4Var.s = true;
                mw3 mw3Var = ij4Var.b;
                mw3Var.getEditText().setEmojiColor(Integer.valueOf(nj4Var.getThemedColor(gyb.xi)));
                mw3Var.setEmojiViewCacheType(25);
                mw3Var.setText(nj4Var.x);
                i2 = ((e) nj4Var).currentAccount;
                qm.r(i2, nj4Var.y);
                yw3 editText = mw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                mw3Var.getEditText().setImeOptions(268435462);
                view = ij4Var;
                break;
            case 3:
                view = new cma(context, (ss9) null);
                break;
            case 4:
                ui4 ui4Var = new ui4(context);
                ui4Var.d = true;
                ui4Var.e = null;
                ImageView imageView = new ImageView(context);
                ui4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ui4Var.addView(imageView, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ui4Var.b = textView;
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
                ui4Var.addView(textView, l3f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ui4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                jb9 jb9Var = new jb9(context);
                kdVar.b = jb9Var;
                jb9Var.f(R.raw.filter_new, 100, 100, null);
                jb9Var.setScaleType(ImageView.ScaleType.CENTER);
                jb9Var.d();
                kdVar.addView(jb9Var, l3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                jb9Var.setOnClickListener(new vh3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new qvb(context);
                break;
            case 7:
                i4 = ((e) nj4Var).currentAccount;
                view = new jj4(this, this.d, nj4Var, i4, nj4Var.r.a);
                break;
            case 8:
                view = new wi4(context);
                break;
            case 9:
                view = new cj4(nj4Var, context);
                break;
            case 10:
                Activity parentActivity = nj4Var.getParentActivity();
                i5 = ((e) nj4Var).currentAccount;
                cybVar2 = ((e) nj4Var).resourceProvider;
                view = new wc8(2, i5, cybVar2, parentActivity);
                break;
            case 11:
                cybVar3 = ((e) nj4Var).resourceProvider;
                view = new dj4(context, cybVar3);
                break;
        }
        return new qf9(view);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        cj4 cj4Var = (cj4) hh9Var.a;
        nj4 nj4Var = this.e;
        cj4Var.e(bn.cloneSpans(nj4Var.x, -1, nj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // lg9
    public final void z(hh9 hh9Var) {
        if (hh9Var.f == 2) {
            pw3 pw3Var = (pw3) hh9Var.a;
            pw3Var.b.m(true);
            pw3Var.b.l();
        }
    }
}
