// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nvc extends FrameLayout {
    public final rrc a;
    public mvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public nvc(Activity activity, rrc rrcVar) {
        super(activity);
        this.a = rrcVar;
        setWillNotDraw(true);
        mvc mvcVar = new mvc(activity, rrcVar);
        this.b = mvcVar;
        addView(mvcVar, b1f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, b1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, b1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new z99(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new z99(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        mvc mvcVar = new mvc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            z99 z99Var = new z99(i, i2, i2, true, null);
            mvcVar.c = z99Var;
            z99Var.N(mvcVar);
        } else {
            mvcVar.a = new z99(i, i2, i2, true, null);
            z99 z99Var2 = new z99(i, i2, i2, true, null);
            mvcVar.b = z99Var2;
            z99Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        mvcVar.a(i3, z, false);
        mvcVar.setAlpha(0.0f);
        mvcVar.setOnBtnClickedListener(this.b.y);
        addView(mvcVar, b1f.a(53.5f, 53.5f, 1));
        mvc mvcVar2 = this.b;
        this.b = mvcVar;
        mvcVar.animate().alpha(1.0f).setDuration(250L).start();
        mvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new hj8((Object) this, (Object) mvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new z99(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new z99(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        String M0;
        TextView textView;
        int visibility;
        TextView textView2;
        if (this.c == i && z == this.b.w) {
            if (getVisibility() != 0) {
                setVisibility(0);
                return;
            }
            return;
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        int M = am.M(53.5f);
        int F = zr8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new z99(R.raw.camera_flip2, M, M, true, null);
                    mvc mvcVar = this.b;
                    mvcVar.c.N(mvcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        mvc mvcVar2 = this.b;
                        z3 = z == mvcVar2.w;
                        z99 z99Var = z ? mvcVar2.b : mvcVar2.a;
                        z99Var.N(mvcVar2);
                        z99Var.u0 = new hvc(this, M, (byte) 1);
                        z99Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        mvc mvcVar3 = this.b;
                        z3 = z == mvcVar3.w;
                        z99 z99Var2 = z ? mvcVar3.b : mvcVar3.a;
                        z99Var2.N(mvcVar3);
                        z99Var2.u0 = new hvc(this, M, (byte) 0);
                        z99Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new z99(R.raw.video_stop, M, M, true, null);
                this.b.b = new z99(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                mvc mvcVar4 = this.b;
                mvcVar4.b.N(mvcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = zr8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : jh6.M0(2131742810, null) : jh6.M0(2131743074, null) : z ? jh6.M0(2131742809, null) : jh6.M0(2131742808, null) : jh6.M0(2131742977, null) : z ? jh6.M0(2131742801, null) : jh6.M0(2131742864, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-am.M(4.0f)).setDuration(140L).setListener(new hj8(this, M0, (byte) 24)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(am.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ivc(this, (byte) 0)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new z99(R.raw.call_mute, M, M, true, null);
            this.b.b = new z99(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            mvc mvcVar5 = this.b;
            mvcVar5.b.N(mvcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = zr8.F(i);
        if (F22 == 0) {
        }
        setContentDescription(M0);
        textView = this.d;
        visibility = textView.getVisibility();
        textView2 = this.e;
        if (visibility != 8) {
        }
        if (textView2.getText().equals(M0)) {
        }
        textView.animate().alpha(0.0f).translationY(-am.M(4.0f)).setDuration(140L).setListener(new hj8(this, M0, (byte) 24)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(am.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ivc(this, (byte) 0)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(lvc lvcVar) {
        this.b.setOnBtnClickedListener(lvcVar);
    }
}
