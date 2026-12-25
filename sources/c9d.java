// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c9d extends FrameLayout {
    public final d5d a;
    public b9d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public c9d(Activity activity, d5d d5dVar) {
        super(activity);
        this.a = d5dVar;
        setWillNotDraw(true);
        b9d b9dVar = new b9d(activity, d5dVar);
        this.b = b9dVar;
        addView(b9dVar, eff.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, eff.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, eff.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new vi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new vi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        b9d b9dVar = new b9d(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            vi9 vi9Var = new vi9(i, i2, i2, true, null);
            b9dVar.c = vi9Var;
            vi9Var.N(b9dVar);
        } else {
            b9dVar.a = new vi9(i, i2, i2, true, null);
            vi9 vi9Var2 = new vi9(i, i2, i2, true, null);
            b9dVar.b = vi9Var2;
            vi9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        b9dVar.a(i3, z, false);
        b9dVar.setAlpha(0.0f);
        b9dVar.setOnBtnClickedListener(this.b.y);
        addView(b9dVar, eff.a(53.5f, 53.5f, 1));
        b9d b9dVar2 = this.b;
        this.b = b9dVar;
        b9dVar.animate().alpha(1.0f).setDuration(250L).start();
        b9dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fg8((Object) this, (Object) b9dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new vi9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new vi9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = cn.M(53.5f);
        int F = k09.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new vi9(R.raw.camera_flip2, M, M, true, null);
                    b9d b9dVar = this.b;
                    b9dVar.c.N(b9dVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        b9d b9dVar2 = this.b;
                        z3 = z == b9dVar2.w;
                        vi9 vi9Var = z ? b9dVar2.b : b9dVar2.a;
                        vi9Var.N(b9dVar2);
                        vi9Var.v0 = new x8d(this, M, (byte) 1);
                        vi9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        b9d b9dVar3 = this.b;
                        z3 = z == b9dVar3.w;
                        vi9 vi9Var2 = z ? b9dVar3.b : b9dVar3.a;
                        vi9Var2.N(b9dVar3);
                        vi9Var2.v0 = new x8d(this, M, (byte) 0);
                        vi9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new vi9(R.raw.video_stop, M, M, true, null);
                this.b.b = new vi9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                b9d b9dVar4 = this.b;
                b9dVar4.b.N(b9dVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = k09.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : uo6.M0(2131742684, null) : uo6.M0(2131742948, null) : z ? uo6.M0(2131742683, null) : uo6.M0(2131742682, null) : uo6.M0(2131742851, null) : z ? uo6.M0(2131742675, null) : uo6.M0(2131742738, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-cn.M(4.0f)).setDuration(140L).setListener(new fg8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(cn.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new e8d(this, (byte) 4)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new vi9(R.raw.call_mute, M, M, true, null);
            this.b.b = new vi9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            b9d b9dVar5 = this.b;
            b9dVar5.b.N(b9dVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = k09.F(i);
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
        textView.animate().alpha(0.0f).translationY(-cn.M(4.0f)).setDuration(140L).setListener(new fg8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(cn.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new e8d(this, (byte) 4)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(a9d a9dVar) {
        this.b.setOnBtnClickedListener(a9dVar);
    }
}
