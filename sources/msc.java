// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class msc extends FrameLayout {
    public final roc a;
    public lsc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public msc(Activity activity, roc rocVar) {
        super(activity);
        this.a = rocVar;
        setWillNotDraw(true);
        lsc lscVar = new lsc(activity, rocVar);
        this.b = lscVar;
        addView(lscVar, vxe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, vxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, vxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new t69(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new t69(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        lsc lscVar = new lsc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            t69 t69Var = new t69(i, i2, i2, true, null);
            lscVar.c = t69Var;
            t69Var.M(lscVar);
        } else {
            lscVar.a = new t69(i, i2, i2, true, null);
            t69 t69Var2 = new t69(i, i2, i2, true, null);
            lscVar.b = t69Var2;
            t69Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        lscVar.a(i3, z, false);
        lscVar.setAlpha(0.0f);
        lscVar.setOnBtnClickedListener(this.b.y);
        addView(lscVar, vxe.a(53.5f, 53.5f, 1));
        lsc lscVar2 = this.b;
        this.b = lscVar;
        lscVar.animate().alpha(1.0f).setDuration(250L).start();
        lscVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ki8((Object) this, (Object) lscVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new t69(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new t69(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = gl.M(53.5f);
        int F = zo8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new t69(R.raw.camera_flip2, M, M, true, null);
                    lsc lscVar = this.b;
                    lscVar.c.M(lscVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        lsc lscVar2 = this.b;
                        z3 = z == lscVar2.w;
                        t69 t69Var = z ? lscVar2.b : lscVar2.a;
                        t69Var.M(lscVar2);
                        t69Var.u0 = new hsc(this, M, (byte) 1);
                        t69Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        lsc lscVar3 = this.b;
                        z3 = z == lscVar3.w;
                        t69 t69Var2 = z ? lscVar3.b : lscVar3.a;
                        t69Var2.M(lscVar3);
                        t69Var2.u0 = new hsc(this, M, (byte) 0);
                        t69Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new t69(R.raw.video_stop, M, M, true, null);
                this.b.b = new t69(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                lsc lscVar4 = this.b;
                lscVar4.b.M(lscVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = zo8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : ue6.M0(2131742878, null) : ue6.M0(2131743142, null) : z ? ue6.M0(2131742877, null) : ue6.M0(2131742876, null) : ue6.M0(2131743045, null) : z ? ue6.M0(2131742869, null) : ue6.M0(2131742932, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new ki8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(gl.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new reb(this, (byte) 25)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new t69(R.raw.call_mute, M, M, true, null);
            this.b.b = new t69(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            lsc lscVar5 = this.b;
            lscVar5.b.M(lscVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = zo8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new ki8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(gl.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new reb(this, (byte) 25)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(ksc kscVar) {
        this.b.setOnBtnClickedListener(kscVar);
    }
}
