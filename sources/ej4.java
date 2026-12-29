// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ej4 extends bh9 {
    public final /* synthetic */ fj4 c;

    public ej4(fj4 fj4Var) {
        this.c = fj4Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 4;
    }

    @Override // gh9
    public final int b() {
        return this.c.K;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        fj4 fj4Var = this.c;
        if (i == fj4Var.R || i == fj4Var.N) {
            return 2;
        }
        if (i == fj4Var.L) {
            return 3;
        }
        if (i < fj4Var.P || i >= fj4Var.Q) {
            return (i == fj4Var.O || i == fj4Var.M) ? 5 : 0;
        }
        return 4;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String str;
        String str2;
        bxb bxbVar;
        fj4 fj4Var = this.c;
        ArrayList arrayList = fj4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = fj4Var.d;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            fj4Var.T = (si4) view;
            fj4Var.t0();
            return;
        }
        if (i2 == 2) {
            fje fjeVar = (fje) view;
            if (i != fj4Var.R) {
                fjeVar.setFixedSize(12);
                return;
            }
            fjeVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                fjeVar.setText(fj6.M0(2131750669, null));
                return;
            } else {
                fjeVar.setText(fj6.M0(2131750670, null));
                return;
            }
        }
        if (i2 == 3) {
            xi4 xi4Var = (xi4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = xi4Var.n;
            bwa bwaVar = xi4Var.c;
            ImageView imageView = xi4Var.d;
            yb ybVar = xi4Var.f;
            yb ybVar2 = xi4Var.h;
            xi4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            bwaVar.l(str3, false);
            if (xi4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = xi4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xi4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                xi4Var.w = f;
                wi4 wi4Var = xi4Var.e;
                wi4Var.d = f;
                wi4Var.invalidate();
                ybVar.setAlpha(xi4Var.w);
                ybVar2.setAlpha(xi4Var.w);
                imageView.setAlpha(xi4Var.w);
                xi4Var.n.setAlpha(1.0f - xi4Var.w);
                bwaVar.setAlpha(xi4Var.w);
                xi4Var.b.setAlpha(1.0f - xi4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    ybVar.setVisibility(8);
                    ybVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                ybVar.setVisibility(0);
                ybVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                gs4 gs4Var = (gs4) view;
                if (gs4Var == fj4Var.S) {
                    fj4Var.S = null;
                }
                if (i == fj4Var.M) {
                    gs4Var.b(fj6.M0(2131748791, null), false);
                    gs4Var.a("", null);
                    return;
                }
                fj4Var.S = gs4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    fj4Var.s0(false);
                    return;
                } else {
                    gs4Var.b(fj6.M0(2131750676, null), false);
                    gs4Var.a("", null);
                    return;
                }
            }
            return;
        }
        sj5 sj5Var = (sj5) view;
        Long l = (Long) fj4Var.h.get(i - fj4Var.P);
        long longValue = l.longValue();
        if (longValue >= 0) {
            k2d b2 = fj4Var.getMessagesController().b2(l);
            str = b2 != null ? faf.r(b2) : null;
            str2 = null;
            bxbVar = b2;
        } else {
            bxb O0 = fj4Var.getMessagesController().O0(Long.valueOf(-longValue));
            if (O0 != null) {
                str = O0.title;
                if (O0.participants_count != 0) {
                    boolean V = qe2.V(O0);
                    int i3 = O0.participants_count;
                    if (V) {
                        str2 = fj6.H(',', "Subscribers", i3);
                        bxbVar = O0;
                    } else {
                        str2 = fj6.H(',', "Members", i3);
                        bxbVar = O0;
                    }
                } else if (qe2.V(O0)) {
                    str2 = fj6.N0("ChannelPublic");
                    bxbVar = O0;
                } else {
                    str2 = fj6.N0("MegaPublic");
                    bxbVar = O0;
                }
            } else {
                str = null;
                str2 = null;
                bxbVar = O0;
            }
        }
        if (arrayList.contains(l)) {
            sj5Var.setForbiddenCheck(false);
            sj5Var.c(fj4Var.e.contains(l), false);
        } else {
            sj5Var.setForbiddenCheck(true);
            sj5Var.c(false, false);
            if (bxbVar instanceof k2d) {
                str2 = ((k2d) bxbVar).bot ? fj6.M0(2131750694, null) : fj6.M0(2131750662, null);
            } else if (bxbVar instanceof bxb) {
                str2 = qe2.V(bxbVar) ? fj6.M0(2131750692, null) : fj6.M0(2131750681, null);
            }
        }
        sj5Var.setTag(l);
        sj5Var.d(bxbVar, str, str2);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        fj4 fj4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new fje(fj4Var.getParentActivity());
            } else if (i == 3) {
                View dj4Var = new dj4(this, fj4Var.getParentActivity(), fj4Var);
                dj4Var.setLayoutParams(new oh9(-1, -2));
                ane.h(yle.X5, null, dj4Var);
                view2 = dj4Var;
            } else if (i == 4) {
                View sj5Var = new sj5(fj4Var.getParentActivity(), 1, 0, false);
                ane.h(yle.X5, null, sj5Var);
                view = sj5Var;
            } else if (i == 5) {
                View gs4Var = new gs4(fj4Var.getParentActivity());
                ane.h(yle.X5, null, gs4Var);
                view = gs4Var;
            }
            return new mg9(view2);
        }
        Activity parentActivity = fj4Var.getParentActivity();
        si4 si4Var = new si4(parentActivity);
        lc9 lc9Var = new lc9(parentActivity);
        lc9Var.f(R.raw.folder_share, 90, 90, null);
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var.d();
        lc9Var.setImportantForAccessibility(2);
        si4Var.addView(lc9Var, euh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        qza qzaVar = new qza(parentActivity);
        si4Var.a = qzaVar;
        ane.X(qzaVar, yle.v6, null);
        qzaVar.setTextSize(1, 14.0f);
        qzaVar.setGravity(17);
        qzaVar.setLines(2);
        si4Var.addView(qzaVar, euh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = si4Var;
        view2 = view;
        return new mg9(view2);
    }
}
