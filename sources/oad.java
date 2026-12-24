// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oad extends FrameLayout {
    public final o6d a;
    public nad b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public oad(Activity activity, o6d o6dVar) {
        super(activity);
        this.a = o6dVar;
        setWillNotDraw(true);
        nad nadVar = new nad(activity, o6dVar);
        this.b = nadVar;
        addView(nadVar, mgf.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, mgf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, mgf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new vj9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new vj9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        nad nadVar = new nad(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            vj9 vj9Var = new vj9(i, i2, i2, true, null);
            nadVar.c = vj9Var;
            vj9Var.N(nadVar);
        } else {
            nadVar.a = new vj9(i, i2, i2, true, null);
            vj9 vj9Var2 = new vj9(i, i2, i2, true, null);
            nadVar.b = vj9Var2;
            vj9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        nadVar.a(i3, z, false);
        nadVar.setAlpha(0.0f);
        nadVar.setOnBtnClickedListener(this.b.y);
        addView(nadVar, mgf.a(53.5f, 53.5f, 1));
        nad nadVar2 = this.b;
        this.b = nadVar;
        nadVar.animate().alpha(1.0f).setDuration(250L).start();
        nadVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fh8((Object) this, (Object) nadVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new vj9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new vj9(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = j19.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new vj9(R.raw.camera_flip2, M, M, true, null);
                    nad nadVar = this.b;
                    nadVar.c.N(nadVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        nad nadVar2 = this.b;
                        z3 = z == nadVar2.w;
                        vj9 vj9Var = z ? nadVar2.b : nadVar2.a;
                        vj9Var.N(nadVar2);
                        vj9Var.v0 = new jad(this, M, (byte) 1);
                        vj9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        nad nadVar3 = this.b;
                        z3 = z == nadVar3.w;
                        vj9 vj9Var2 = z ? nadVar3.b : nadVar3.a;
                        vj9Var2.N(nadVar3);
                        vj9Var2.v0 = new jad(this, M, (byte) 0);
                        vj9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new vj9(R.raw.video_stop, M, M, true, null);
                this.b.b = new vj9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                nad nadVar4 = this.b;
                nadVar4.b.N(nadVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = j19.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : xo6.M0(2131742681, null) : xo6.M0(2131742945, null) : z ? xo6.M0(2131742680, null) : xo6.M0(2131742679, null) : xo6.M0(2131742848, null) : z ? xo6.M0(2131742672, null) : xo6.M0(2131742735, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-cn.M(4.0f)).setDuration(140L).setListener(new fh8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(cn.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new q9d(this, (byte) 4)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new vj9(R.raw.call_mute, M, M, true, null);
            this.b.b = new vj9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            nad nadVar5 = this.b;
            nadVar5.b.N(nadVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = j19.F(i);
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
        textView.animate().alpha(0.0f).translationY(-cn.M(4.0f)).setDuration(140L).setListener(new fh8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(cn.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new q9d(this, (byte) 4)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(mad madVar) {
        this.b.setOnBtnClickedListener(madVar);
    }
}
