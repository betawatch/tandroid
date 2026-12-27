// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ute extends FrameLayout {
    public final upe a;
    public tte b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ute(Activity activity, upe upeVar) {
        super(activity);
        this.a = upeVar;
        setWillNotDraw(true);
        tte tteVar = new tte(activity, upeVar);
        this.b = tteVar;
        addView(tteVar, tzg.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, tzg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tzg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new qj9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new qj9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        tte tteVar = new tte(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            qj9 qj9Var = new qj9(i, i2, i2, true, null);
            tteVar.c = qj9Var;
            qj9Var.N(tteVar);
        } else {
            tteVar.a = new qj9(i, i2, i2, true, null);
            qj9 qj9Var2 = new qj9(i, i2, i2, true, null);
            tteVar.b = qj9Var2;
            qj9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        tteVar.a(i3, z, false);
        tteVar.setAlpha(0.0f);
        tteVar.setOnBtnClickedListener(this.b.y);
        addView(tteVar, tzg.a(53.5f, 53.5f, 1));
        tte tteVar2 = this.b;
        this.b = tteVar;
        tteVar.animate().alpha(1.0f).setDuration(250L).start();
        tteVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ah8((Object) this, (Object) tteVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new qj9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new qj9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, boolean z2) {
        int i2;
        String M0;
        TextView textView;
        int visibility;
        TextView textView2;
        boolean z3;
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
        int M = an.M(53.5f);
        int F = g19.F(i);
        boolean z4 = true;
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        int i3 = this.c;
                        if (i3 == 5) {
                            tte tteVar = this.b;
                            z3 = z == tteVar.w;
                            qj9 qj9Var = z ? tteVar.b : tteVar.a;
                            qj9Var.N(tteVar);
                            qj9Var.v0 = new pte(this, M, (byte) 1);
                            qj9Var.start();
                            i2 = 1;
                            z4 = z3;
                        } else if (i3 == 2) {
                            b(R.raw.bt_to_speaker, M, i, z);
                            i2 = 1;
                        } else if (i3 != 4) {
                            a(M);
                        }
                    } else if (F == 4) {
                        int i4 = this.c;
                        if (i4 == 4) {
                            tte tteVar2 = this.b;
                            z3 = z == tteVar2.w;
                            qj9 qj9Var2 = z ? tteVar2.b : tteVar2.a;
                            qj9Var2.N(tteVar2);
                            qj9Var2.v0 = new pte(this, M, (byte) 0);
                            qj9Var2.start();
                            i2 = 1;
                            z4 = z3;
                        } else if (i4 == 2) {
                            b(R.raw.speaker_to_bt, M, i, z);
                            i2 = 1;
                        } else if (i4 != 5) {
                            c(M);
                        }
                    }
                } else if (this.c != 3) {
                    i2 = 1;
                    this.b.a = new qj9(R.raw.video_stop, M, M, true, null);
                    this.b.b = new qj9(R.raw.video_stop, M, M, true, null);
                    this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                    tte tteVar3 = this.b;
                    tteVar3.b.N(tteVar3);
                }
                i2 = 1;
            } else {
                i2 = 1;
                int i5 = this.c;
                if (i5 == 5 || i5 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z4 = true;
                } else if (i5 != 2) {
                    this.b.c = new qj9(R.raw.camera_flip2, M, M, true, null);
                    tte tteVar4 = this.b;
                    tteVar4.c.N(tteVar4);
                }
            }
            if (!z4) {
                this.b.a(i, z, (this.c == 0 || z2) ? 0 : i2);
            }
            int F2 = g19.F(i);
            M0 = F2 == 0 ? F2 != i2 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : qo6.M0(2131742684, null) : qo6.M0(2131742948, null) : z ? qo6.M0(2131742683, null) : qo6.M0(2131742682, null) : qo6.M0(2131742851, null) : z ? qo6.M0(2131742675, null) : qo6.M0(2131742738, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-an.M(4.0f)).setDuration(140L).setListener(new ah8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(an.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new dqe(this, (byte) 5)).start();
            }
            this.c = i;
        }
        i2 = 1;
        if (this.c != 1) {
            this.b.a = new qj9(R.raw.call_mute, M, M, true, null);
            this.b.b = new qj9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            tte tteVar5 = this.b;
            tteVar5.b.N(tteVar5);
        }
        z4 = false;
        if (!z4) {
        }
        int F22 = g19.F(i);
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
        textView.animate().alpha(0.0f).translationY(-an.M(4.0f)).setDuration(140L).setListener(new ah8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(an.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new dqe(this, (byte) 5)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(ste steVar) {
        this.b.setOnBtnClickedListener(steVar);
    }
}
