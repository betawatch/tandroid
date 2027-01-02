// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cwf extends FrameLayout {
    public final isf a;
    public bwf b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public cwf(Activity activity, isf isfVar) {
        super(activity);
        this.a = isfVar;
        setWillNotDraw(true);
        bwf bwfVar = new bwf(activity, isfVar);
        this.b = bwfVar;
        addView(bwfVar, f2i.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, f2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, f2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new n39(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new n39(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        bwf bwfVar = new bwf(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            n39 n39Var = new n39(i, i2, i2, true, null);
            bwfVar.c = n39Var;
            n39Var.N(bwfVar);
        } else {
            bwfVar.a = new n39(i, i2, i2, true, null);
            n39 n39Var2 = new n39(i, i2, i2, true, null);
            bwfVar.b = n39Var2;
            n39Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        bwfVar.a(i3, z, false);
        bwfVar.setAlpha(0.0f);
        bwfVar.setOnBtnClickedListener(this.b.y);
        addView(bwfVar, f2i.a(53.5f, 53.5f, 1));
        bwf bwfVar2 = this.b;
        this.b = bwfVar;
        bwfVar.animate().alpha(1.0f).setDuration(250L).start();
        bwfVar2.animate().alpha(0.0f).setDuration(250L).setListener(new t38((Object) this, (Object) bwfVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new n39(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new n39(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = pm.M(53.5f);
        int F = qm8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new n39(R.raw.camera_flip2, M, M, true, null);
                    bwf bwfVar = this.b;
                    bwfVar.c.N(bwfVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        bwf bwfVar2 = this.b;
                        z3 = z == bwfVar2.w;
                        n39 n39Var = z ? bwfVar2.b : bwfVar2.a;
                        n39Var.N(bwfVar2);
                        n39Var.v0 = new xvf(this, M, (byte) 1);
                        n39Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        bwf bwfVar3 = this.b;
                        z3 = z == bwfVar3.w;
                        n39 n39Var2 = z ? bwfVar3.b : bwfVar3.a;
                        n39Var2.N(bwfVar3);
                        n39Var2.v0 = new xvf(this, M, (byte) 0);
                        n39Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new n39(R.raw.video_stop, M, M, true, null);
                this.b.b = new n39(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                bwf bwfVar4 = this.b;
                bwfVar4.b.N(bwfVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = qm8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : md6.M0(2131742585, null) : md6.M0(2131742849, null) : z ? md6.M0(2131742584, null) : md6.M0(2131742583, null) : md6.M0(2131742752, null) : z ? md6.M0(2131742576, null) : md6.M0(2131742639, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-pm.M(4.0f)).setDuration(140L).setListener(new t38(this, M0, (byte) 26)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(pm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new hsf(this, (byte) 6)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new n39(R.raw.call_mute, M, M, true, null);
            this.b.b = new n39(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            bwf bwfVar5 = this.b;
            bwfVar5.b.N(bwfVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = qm8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-pm.M(4.0f)).setDuration(140L).setListener(new t38(this, M0, (byte) 26)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(pm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new hsf(this, (byte) 6)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(awf awfVar) {
        this.b.setOnBtnClickedListener(awfVar);
    }
}
