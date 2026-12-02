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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ih4 extends ka {
    public final Context d;
    public final /* synthetic */ lh4 e;

    public ih4(lh4 lh4Var, Context context) {
        this.e = lh4Var;
        this.d = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // cc9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // cc9
    public final int d(int i) {
        bh4 bh4Var = (bh4) this.e.Q.get(i);
        if (bh4Var == null) {
            return 3;
        }
        return bh4Var.a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String M0;
        int i2;
        lh4 lh4Var = this.e;
        ArrayList arrayList = lh4Var.Q;
        bh4 bh4Var = (bh4) arrayList.get(i);
        if (bh4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((bh4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = zc9Var.f;
            View view = zc9Var.a;
            if (i4 == 0) {
                li5 li5Var = (li5) view;
                boolean z3 = bh4Var.f;
                String str = bh4Var.d;
                if (z3) {
                    li5Var.setText(lh4.E0(0, str, false));
                    return;
                } else {
                    li5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                agc agcVar = (agc) view;
                String str2 = bh4Var.i;
                if (str2 != null) {
                    agcVar.d(str2, bh4Var.d, null, z2);
                    return;
                }
                long j = bh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = lh4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        agcVar.d(X1, null, X1.bot ? ue6.M0(2131753141, null) : X1.contact ? ue6.M0(2131750749, null) : ue6.M0(2131750676, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = lh4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ae2.Y(M02)) {
                        M0 = ue6.M0(2131751947, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = ae2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? ue6.H(',', "Subscribers", i5) : ue6.H(',', "Members", i5);
                    } else {
                        M0 = !ae2.t0(M02) ? (!ae2.T(M02) || M02.megagroup) ? ue6.M0(2131748384, null) : ue6.M0(2131752291, null) : (!ae2.T(M02) || M02.megagroup) ? ue6.M0(2131748381, null) : ue6.M0(2131752280, null);
                    }
                    agcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((nqb) view).setText(bh4Var.d);
                        break;
                    case 7:
                        ((fh4) view).e(bh4Var.m, z2);
                        break;
                    case 8:
                        sg4 sg4Var = (sg4) view;
                        if (sg4Var.c != z2) {
                            sg4Var.c = z2;
                            sg4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        zg4 zg4Var = (zg4) view;
                        lh4Var.J = zg4Var;
                        zg4Var.e(gm.cloneSpans(lh4Var.x, -1, zg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        lh4Var.J.d(lh4Var.getUserConfig().p() ? lh4Var.F : -1, false);
                        lh4Var.J.setText(ue6.M0(2131750574, null));
                        break;
                    case 10:
                        n88 n88Var = (n88) view;
                        n88Var.setCloseAsLock(!lh4Var.getUserConfig().p());
                        n88Var.a(lh4Var.getUserConfig().p() ? lh4Var.F : -1, false);
                        n88Var.setOnColorClick(new gy1(this, n88Var, (byte) 21));
                        break;
                    case 11:
                        ah4 ah4Var = (ah4) view;
                        lh4Var.K = ah4Var;
                        ah4Var.setText(bh4Var.d);
                        ri riVar = ah4Var.r;
                        riVar.setText(bh4Var.e);
                        riVar.setOnClickListener(bh4Var.c);
                        break;
                }
                return;
            }
            qg4 qg4Var = (qg4) view;
            boolean z4 = bh4Var.l;
            ImageView imageView = qg4Var.a;
            TextView textView = qg4Var.b;
            cub.s(imageView, z4 ? etb.q7 : etb.o6, null, PorterDuff.Mode.MULTIPLY);
            cub.X(textView, z4 ? etb.p7 : etb.q6, null);
            int i6 = bh4Var.k;
            String str3 = bh4Var.d;
            ImageView imageView2 = qg4Var.a;
            int i7 = ue6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (ue6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = gl.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = qg4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                qg4Var.e = Boolean.valueOf(z);
                if (qg4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? gl.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(q53.h).start();
                } else {
                    textView.setTranslationX(z ? gl.M(i7 * (-7)) : 0.0f);
                }
            }
            qg4Var.d = z2;
            qg4Var.setWillNotDraw(!z2);
            qg4Var.c = i6;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        atb atbVar2;
        atb atbVar3;
        Context context = this.d;
        lh4 lh4Var = this.e;
        switch (i) {
            case 0:
                view2 = new li5(context, 22);
                view = view2;
                break;
            case 1:
                agc agcVar = new agc(context, 6, 0, false);
                agcVar.setSelfAsSavedMessages(true);
                view = agcVar;
                break;
            case 2:
                wra wraVar = (wra) lh4Var.fragmentView;
                String M0 = ue6.M0(2131750689, null);
                atbVar = ((e) lh4Var).resourceProvider;
                gh4 gh4Var = new gh4(this.d, wraVar, M0, false, 12, atbVar);
                lh4Var.L = gh4Var;
                gh4Var.r = false;
                gh4Var.s = true;
                tu3 tu3Var = gh4Var.b;
                tu3Var.getEditText().setEmojiColor(Integer.valueOf(lh4Var.getThemedColor(etb.Fi)));
                tu3Var.setEmojiViewCacheType(25);
                tu3Var.setText(lh4Var.x);
                i2 = ((e) lh4Var).currentAccount;
                vl.r(i2, lh4Var.y);
                fv3 editText = tu3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                tu3Var.getEditText().setImeOptions(268435462);
                view = gh4Var;
                break;
            case 3:
                view = new pha(context, (nm9) null);
                break;
            case 4:
                qg4 qg4Var = new qg4(context);
                qg4Var.d = true;
                qg4Var.e = null;
                ImageView imageView = new ImageView(context);
                qg4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                qg4Var.addView(imageView, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                qg4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (ue6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(ue6.a0 ? 5 : 3);
                boolean z = ue6.a0;
                qg4Var.addView(textView, vxe.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = qg4Var;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                w69 w69Var = new w69(context);
                ycVar.b = w69Var;
                w69Var.f(R.raw.filter_new, 100, 100, null);
                w69Var.setScaleType(ImageView.ScaleType.CENTER);
                w69Var.d();
                ycVar.addView(w69Var, vxe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                w69Var.setOnClickListener(new ri3(ycVar, (byte) 13));
                view2 = ycVar;
                view = view2;
                break;
            case 6:
            default:
                view = new nqb(context);
                break;
            case 7:
                i4 = ((e) lh4Var).currentAccount;
                view = new hh4(this, this.d, lh4Var, i4, lh4Var.r.a);
                break;
            case 8:
                view = new sg4(context);
                break;
            case 9:
                view = new zg4(lh4Var, context);
                break;
            case 10:
                Activity parentActivity = lh4Var.getParentActivity();
                i5 = ((e) lh4Var).currentAccount;
                atbVar2 = ((e) lh4Var).resourceProvider;
                view = new n88(2, i5, atbVar2, parentActivity);
                break;
            case 11:
                atbVar3 = ((e) lh4Var).resourceProvider;
                view = new ah4(context, atbVar3);
                break;
        }
        return new eb9(view);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        zg4 zg4Var = (zg4) zc9Var.a;
        lh4 lh4Var = this.e;
        zg4Var.e(gm.cloneSpans(lh4Var.x, -1, lh4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // cc9
    public final void z(zc9 zc9Var) {
        if (zc9Var.f == 2) {
            wu3 wu3Var = (wu3) zc9Var.a;
            wu3Var.b.m(true);
            wu3Var.b.l();
        }
    }
}
