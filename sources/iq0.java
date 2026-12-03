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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class iq0 extends p21 {
    public final stb a;
    public final gq0 b;
    public final hq0 c;
    public final TextView d;
    public final TextView e;
    public jq0 f;
    public int h;

    public iq0(Context context, stb stbVar) {
        super(context, stbVar);
        this.h = 0;
        this.a = stbVar;
        gq0 gq0Var = new gq0(pl.M(10.0f));
        gq0Var.a.setColor(wtb.v0(wtb.wj, stbVar));
        this.b = gq0Var;
        setBackground(gq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hq0 hq0Var = new hq0(context, imageView);
        this.c = hq0Var;
        imageView.setImageDrawable(hq0Var);
        addView(imageView, sye.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = wtb.yj;
        uub.X(textView, i, stbVar);
        textView.setTypeface(pl.o());
        TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        uub.X(m, i, stbVar);
        linearLayout.addView(m, sye.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((o21) null);
                return;
            }
            stb stbVar = this.a;
            final byte b = 1;
            if (i == 1) {
                s31 s31Var = new s31(stbVar, getContext(), true);
                s31Var.e(qf6.M0(2131753059, null));
                final byte b2 = 0;
                s31Var.b = new Runnable(this) { // from class: fq0
                    public final /* synthetic */ iq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        iq0 iq0Var = this.b;
                        switch (b3) {
                            case 0:
                                u31 bulletin = iq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                jq0 jq0Var = iq0Var.f;
                                if (jq0Var != null) {
                                    jq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                u31 bulletin2 = iq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                jq0 jq0Var2 = iq0Var.f;
                                if (jq0Var2 != null && (file = jq0Var2.d) != null && file.exists()) {
                                    File file2 = jq0Var2.d;
                                    pl.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s31Var.d = getBulletin();
                }
                setButton(s31Var);
                return;
            }
            if (i == 2) {
                s31 s31Var2 = new s31(stbVar, getContext(), true);
                s31Var2.e(qf6.M0(2131753058, null));
                s31Var2.b = new Runnable(this) { // from class: fq0
                    public final /* synthetic */ iq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        iq0 iq0Var = this.b;
                        switch (b3) {
                            case 0:
                                u31 bulletin = iq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                jq0 jq0Var = iq0Var.f;
                                if (jq0Var != null) {
                                    jq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                u31 bulletin2 = iq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                jq0 jq0Var2 = iq0Var.f;
                                if (jq0Var2 != null && (file = jq0Var2.d) != null && file.exists()) {
                                    File file2 = jq0Var2.d;
                                    pl.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s31Var2.d = getBulletin();
                }
                setButton(s31Var2);
            }
        }
    }

    public final boolean g(jq0 jq0Var) {
        jq0 jq0Var2 = this.f;
        hq0 hq0Var = this.c;
        if (jq0Var2 != jq0Var) {
            um umVar = hq0Var.k;
            hq0Var.h = false;
            umVar.getClass();
            umVar.e(true, 0.0f);
            l79 l79Var = hq0Var.l;
            if (l79Var != null) {
                l79Var.y(true);
                hq0Var.l = null;
            }
            um umVar2 = hq0Var.i;
            hq0Var.f = false;
            umVar2.getClass();
            umVar2.e(true, 0.0f);
        }
        this.f = jq0Var;
        this.d.setText(jq0Var.c);
        boolean c = jq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = jq0Var.b();
            hq0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            hq0Var.f = z;
            if (z) {
                hq0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            hq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(qf6.M0(2131753056, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(pl.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(pl.j0(((Long) obj).longValue(), false, false) + " / " + pl.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (jq0Var.i) {
            u31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (jq0Var.h) {
            textView.setText(qf6.M0(2131753057, null));
            setButton(2);
            if (!hq0Var.h) {
                hq0Var.h = true;
                l79 l79Var2 = new l79(R.raw.contact_check, pl.M(40.0f), pl.M(40.0f));
                hq0Var.l = l79Var2;
                l79Var2.N(hq0Var.a);
                hq0Var.l.F(true);
                hq0Var.l.start();
                hq0Var.g = 1.0f;
            }
            u31 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // p21, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        gq0 gq0Var = this.b;
        gq0Var.getClass();
        boolean z = i >= 0;
        gq0Var.e = z;
        if (z) {
            gq0Var.f = i;
        }
        gq0Var.invalidateSelf();
    }

    @Override // y21, ptb
    public final void updateColors() {
        super.updateColors();
        gq0 gq0Var = this.b;
        if (gq0Var != null) {
            try {
                gq0Var.a.setColor(wtb.v0(wtb.wj, this.a));
                gq0Var.invalidateSelf();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
