// default package

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kq0 extends q21 {
    public final wqb a;
    public final iq0 b;
    public final jq0 c;
    public final TextView d;
    public final TextView e;
    public lq0 f;
    public int h;

    public kq0(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.h = 0;
        this.a = wqbVar;
        iq0 iq0Var = new iq0(hm.L(10.0f));
        iq0Var.a.setColor(brb.v0(brb.wj, wqbVar));
        this.b = iq0Var;
        setBackground(iq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jq0 jq0Var = new jq0(context, imageView);
        this.c = jq0Var;
        imageView.setImageDrawable(jq0Var);
        addView(imageView, dve.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = brb.yj;
        asb.X(textView, i, wqbVar);
        textView.setTypeface(hm.o());
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        asb.X(m, i, wqbVar);
        linearLayout.addView(m, dve.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((p21) null);
                return;
            }
            wqb wqbVar = this.a;
            final byte b = 1;
            if (i == 1) {
                t31 t31Var = new t31(wqbVar, getContext(), true);
                t31Var.e(nd6.M0(2131753035, null));
                final byte b2 = 0;
                t31Var.b = new Runnable(this) { // from class: hq0
                    public final /* synthetic */ kq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        kq0 kq0Var = this.b;
                        switch (b3) {
                            case 0:
                                v31 bulletin = kq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lq0 lq0Var = kq0Var.f;
                                if (lq0Var != null) {
                                    lq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                v31 bulletin2 = kq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lq0 lq0Var2 = kq0Var.f;
                                if (lq0Var2 != null && (file = lq0Var2.d) != null && file.exists()) {
                                    File file2 = lq0Var2.d;
                                    hm.s2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    t31Var.d = getBulletin();
                }
                setButton(t31Var);
                return;
            }
            if (i == 2) {
                t31 t31Var2 = new t31(wqbVar, getContext(), true);
                t31Var2.e(nd6.M0(2131753034, null));
                t31Var2.b = new Runnable(this) { // from class: hq0
                    public final /* synthetic */ kq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        kq0 kq0Var = this.b;
                        switch (b3) {
                            case 0:
                                v31 bulletin = kq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lq0 lq0Var = kq0Var.f;
                                if (lq0Var != null) {
                                    lq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                v31 bulletin2 = kq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lq0 lq0Var2 = kq0Var.f;
                                if (lq0Var2 != null && (file = lq0Var2.d) != null && file.exists()) {
                                    File file2 = lq0Var2.d;
                                    hm.s2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    t31Var2.d = getBulletin();
                }
                setButton(t31Var2);
            }
        }
    }

    public final boolean g(lq0 lq0Var) {
        lq0 lq0Var2 = this.f;
        jq0 jq0Var = this.c;
        if (lq0Var2 != lq0Var) {
            mn mnVar = jq0Var.k;
            jq0Var.h = false;
            mnVar.getClass();
            mnVar.e(true, 0.0f);
            q49 q49Var = jq0Var.l;
            if (q49Var != null) {
                q49Var.x(true);
                jq0Var.l = null;
            }
            mn mnVar2 = jq0Var.i;
            jq0Var.f = false;
            mnVar2.getClass();
            mnVar2.e(true, 0.0f);
        }
        this.f = lq0Var;
        this.d.setText(lq0Var.c);
        boolean c = lq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = lq0Var.b();
            jq0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            jq0Var.f = z;
            if (z) {
                jq0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            jq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(nd6.M0(2131753032, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(hm.i0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(hm.i0(((Long) obj).longValue(), false, false) + " / " + hm.i0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (lq0Var.i) {
            v31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (lq0Var.h) {
            textView.setText(nd6.M0(2131753033, null));
            setButton(2);
            if (!jq0Var.h) {
                jq0Var.h = true;
                q49 q49Var2 = new q49(R.raw.contact_check, hm.L(40.0f), hm.L(40.0f));
                jq0Var.l = q49Var2;
                q49Var2.M(jq0Var.a);
                jq0Var.l.E(true);
                jq0Var.l.start();
                jq0Var.g = 1.0f;
            }
            v31 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // q21, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        iq0 iq0Var = this.b;
        iq0Var.getClass();
        boolean z = i >= 0;
        iq0Var.e = z;
        if (z) {
            iq0Var.f = i;
        }
        iq0Var.invalidateSelf();
    }

    @Override // z21, tqb
    public final void updateColors() {
        super.updateColors();
        iq0 iq0Var = this.b;
        if (iq0Var != null) {
            try {
                iq0Var.a.setColor(brb.v0(brb.wj, this.a));
                iq0Var.invalidateSelf();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
