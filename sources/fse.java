// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fse extends FrameLayout {
    public final foe a;
    public ese b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public fse(Activity activity, foe foeVar) {
        super(activity);
        this.a = foeVar;
        setWillNotDraw(true);
        ese eseVar = new ese(activity, foeVar);
        this.b = eseVar;
        addView(eseVar, hyg.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, hyg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, hyg.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new qi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new qi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        ese eseVar = new ese(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            qi9 qi9Var = new qi9(i, i2, i2, true, null);
            eseVar.c = qi9Var;
            qi9Var.N(eseVar);
        } else {
            eseVar.a = new qi9(i, i2, i2, true, null);
            qi9 qi9Var2 = new qi9(i, i2, i2, true, null);
            eseVar.b = qi9Var2;
            qi9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        eseVar.a(i3, z, false);
        eseVar.setAlpha(0.0f);
        eseVar.setOnBtnClickedListener(this.b.y);
        addView(eseVar, hyg.a(53.5f, 53.5f, 1));
        ese eseVar2 = this.b;
        this.b = eseVar;
        eseVar.animate().alpha(1.0f).setDuration(250L).start();
        eseVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ag8((Object) this, (Object) eseVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new qi9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new qi9(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = g09.F(i);
        boolean z4 = true;
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        int i3 = this.c;
                        if (i3 == 5) {
                            ese eseVar = this.b;
                            z3 = z == eseVar.w;
                            qi9 qi9Var = z ? eseVar.b : eseVar.a;
                            qi9Var.N(eseVar);
                            qi9Var.v0 = new ase(this, M, (byte) 1);
                            qi9Var.start();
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
                            ese eseVar2 = this.b;
                            z3 = z == eseVar2.w;
                            qi9 qi9Var2 = z ? eseVar2.b : eseVar2.a;
                            qi9Var2.N(eseVar2);
                            qi9Var2.v0 = new ase(this, M, (byte) 0);
                            qi9Var2.start();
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
                    this.b.a = new qi9(R.raw.video_stop, M, M, true, null);
                    this.b.b = new qi9(R.raw.video_stop, M, M, true, null);
                    this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                    ese eseVar3 = this.b;
                    eseVar3.b.N(eseVar3);
                }
                i2 = 1;
            } else {
                i2 = 1;
                int i5 = this.c;
                if (i5 == 5 || i5 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z4 = true;
                } else if (i5 != 2) {
                    this.b.c = new qi9(R.raw.camera_flip2, M, M, true, null);
                    ese eseVar4 = this.b;
                    eseVar4.c.N(eseVar4);
                }
            }
            if (!z4) {
                this.b.a(i, z, (this.c == 0 || z2) ? 0 : i2);
            }
            int F2 = g09.F(i);
            M0 = F2 == 0 ? F2 != i2 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : oo6.M0(2131742684, null) : oo6.M0(2131742948, null) : z ? oo6.M0(2131742683, null) : oo6.M0(2131742682, null) : oo6.M0(2131742851, null) : z ? oo6.M0(2131742675, null) : oo6.M0(2131742738, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-an.M(4.0f)).setDuration(140L).setListener(new ag8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(an.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ooe(this, (byte) 5)).start();
            }
            this.c = i;
        }
        i2 = 1;
        if (this.c != 1) {
            this.b.a = new qi9(R.raw.call_mute, M, M, true, null);
            this.b.b = new qi9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            ese eseVar5 = this.b;
            eseVar5.b.N(eseVar5);
        }
        z4 = false;
        if (!z4) {
        }
        int F22 = g09.F(i);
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
        textView.animate().alpha(0.0f).translationY(-an.M(4.0f)).setDuration(140L).setListener(new ag8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(an.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ooe(this, (byte) 5)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(dse dseVar) {
        this.b.setOnBtnClickedListener(dseVar);
    }
}
