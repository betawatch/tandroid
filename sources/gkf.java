// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gkf extends FrameLayout {
    public final jgf a;
    public fkf b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public gkf(Activity activity, jgf jgfVar) {
        super(activity);
        this.a = jgfVar;
        setWillNotDraw(true);
        fkf fkfVar = new fkf(activity, jgfVar);
        this.b = fkfVar;
        addView(fkfVar, nqh.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, nqh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, nqh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new pa9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new pa9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        fkf fkfVar = new fkf(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            pa9 pa9Var = new pa9(i, i2, i2, true, null);
            fkfVar.c = pa9Var;
            pa9Var.N(fkfVar);
        } else {
            fkfVar.a = new pa9(i, i2, i2, true, null);
            pa9 pa9Var2 = new pa9(i, i2, i2, true, null);
            fkfVar.b = pa9Var2;
            pa9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        fkfVar.a(i3, z, false);
        fkfVar.setAlpha(0.0f);
        fkfVar.setOnBtnClickedListener(this.b.y);
        addView(fkfVar, nqh.a(53.5f, 53.5f, 1));
        fkf fkfVar2 = this.b;
        this.b = fkfVar;
        fkfVar.animate().alpha(1.0f).setDuration(250L).start();
        fkfVar2.animate().alpha(0.0f).setDuration(250L).setListener(new e98((Object) this, (Object) fkfVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new pa9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new pa9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = nm.M(53.5f);
        int F = vs8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new pa9(R.raw.camera_flip2, M, M, true, null);
                    fkf fkfVar = this.b;
                    fkfVar.c.N(fkfVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        fkf fkfVar2 = this.b;
                        z3 = z == fkfVar2.w;
                        pa9 pa9Var = z ? fkfVar2.b : fkfVar2.a;
                        pa9Var.N(fkfVar2);
                        pa9Var.v0 = new bkf(this, M, (byte) 1);
                        pa9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        fkf fkfVar3 = this.b;
                        z3 = z == fkfVar3.w;
                        pa9 pa9Var2 = z ? fkfVar3.b : fkfVar3.a;
                        pa9Var2.N(fkfVar3);
                        pa9Var2.v0 = new bkf(this, M, (byte) 0);
                        pa9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new pa9(R.raw.video_stop, M, M, true, null);
                this.b.b = new pa9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                fkf fkfVar4 = this.b;
                fkfVar4.b.N(fkfVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = vs8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : ki6.M0(2131742684, null) : ki6.M0(2131742948, null) : z ? ki6.M0(2131742683, null) : ki6.M0(2131742682, null) : ki6.M0(2131742851, null) : z ? ki6.M0(2131742675, null) : ki6.M0(2131742738, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-nm.M(4.0f)).setDuration(140L).setListener(new e98(this, M0, (byte) 26)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(nm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new igf(this, (byte) 6)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new pa9(R.raw.call_mute, M, M, true, null);
            this.b.b = new pa9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            fkf fkfVar5 = this.b;
            fkfVar5.b.N(fkfVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = vs8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-nm.M(4.0f)).setDuration(140L).setListener(new e98(this, M0, (byte) 26)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(nm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new igf(this, (byte) 6)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(ekf ekfVar) {
        this.b.setOnBtnClickedListener(ekfVar);
    }
}
