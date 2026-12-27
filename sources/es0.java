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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class es0 extends l41 {
    public final krd a;
    public final cs0 b;
    public final ds0 c;
    public final TextView d;
    public final TextView e;
    public fs0 f;
    public int h;

    public es0(Context context, krd krdVar) {
        super(context, krdVar);
        this.h = 0;
        this.a = krdVar;
        cs0 cs0Var = new cs0(an.M(10.0f));
        cs0Var.a.setColor(ord.u0(ord.oj, krdVar));
        this.b = cs0Var;
        setBackground(cs0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ds0 ds0Var = new ds0(context, imageView);
        this.c = ds0Var;
        imageView.setImageDrawable(ds0Var);
        addView(imageView, tzg.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = ord.qj;
        qsd.X(textView, i, krdVar);
        textView.setTypeface(an.o());
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        qsd.X(l, i, krdVar);
        linearLayout.addView(l, tzg.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((k41) null);
                return;
            }
            krd krdVar = this.a;
            final byte b = 1;
            if (i == 1) {
                o51 o51Var = new o51(krdVar, getContext(), true);
                o51Var.e(qo6.M0(2131753029, null));
                final byte b2 = 0;
                o51Var.b = new Runnable(this) { // from class: bs0
                    public final /* synthetic */ es0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        es0 es0Var = this.b;
                        switch (b3) {
                            case 0:
                                q51 bulletin = es0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                fs0 fs0Var = es0Var.f;
                                if (fs0Var != null) {
                                    fs0Var.a();
                                    break;
                                }
                                break;
                            default:
                                q51 bulletin2 = es0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                fs0 fs0Var2 = es0Var.f;
                                if (fs0Var2 != null && (file = fs0Var2.d) != null && file.exists()) {
                                    File file2 = fs0Var2.d;
                                    an.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    o51Var.d = getBulletin();
                }
                setButton(o51Var);
                return;
            }
            if (i == 2) {
                o51 o51Var2 = new o51(krdVar, getContext(), true);
                o51Var2.e(qo6.M0(2131753028, null));
                o51Var2.b = new Runnable(this) { // from class: bs0
                    public final /* synthetic */ es0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        es0 es0Var = this.b;
                        switch (b3) {
                            case 0:
                                q51 bulletin = es0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                fs0 fs0Var = es0Var.f;
                                if (fs0Var != null) {
                                    fs0Var.a();
                                    break;
                                }
                                break;
                            default:
                                q51 bulletin2 = es0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                fs0 fs0Var2 = es0Var.f;
                                if (fs0Var2 != null && (file = fs0Var2.d) != null && file.exists()) {
                                    File file2 = fs0Var2.d;
                                    an.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    o51Var2.d = getBulletin();
                }
                setButton(o51Var2);
            }
        }
    }

    public final boolean g(fs0 fs0Var) {
        fs0 fs0Var2 = this.f;
        ds0 ds0Var = this.c;
        if (fs0Var2 != fs0Var) {
            go goVar = ds0Var.k;
            ds0Var.h = false;
            goVar.getClass();
            goVar.f(true, 0.0f);
            qj9 qj9Var = ds0Var.l;
            if (qj9Var != null) {
                qj9Var.y(true);
                ds0Var.l = null;
            }
            go goVar2 = ds0Var.i;
            ds0Var.f = false;
            goVar2.getClass();
            goVar2.f(true, 0.0f);
        }
        this.f = fs0Var;
        this.d.setText(fs0Var.c);
        boolean c = fs0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = fs0Var.b();
            ds0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            ds0Var.f = z;
            if (z) {
                ds0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            ds0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(qo6.M0(2131753026, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(an.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(an.j0(((Long) obj).longValue(), false, false) + " / " + an.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (fs0Var.i) {
            q51 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (fs0Var.h) {
            textView.setText(qo6.M0(2131753027, null));
            setButton(2);
            if (!ds0Var.h) {
                ds0Var.h = true;
                qj9 qj9Var2 = new qj9(R.raw.contact_check, an.M(40.0f), an.M(40.0f));
                ds0Var.l = qj9Var2;
                qj9Var2.N(ds0Var.a);
                ds0Var.l.F(true);
                ds0Var.l.start();
                ds0Var.g = 1.0f;
            }
            q51 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // l41, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        cs0 cs0Var = this.b;
        cs0Var.getClass();
        boolean z = i >= 0;
        cs0Var.e = z;
        if (z) {
            cs0Var.f = i;
        }
        cs0Var.invalidateSelf();
    }

    @Override // u41, hrd
    public final void updateColors() {
        super.updateColors();
        cs0 cs0Var = this.b;
        if (cs0Var != null) {
            try {
                cs0Var.a.setColor(ord.u0(ord.oj, this.a));
                cs0Var.invalidateSelf();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
