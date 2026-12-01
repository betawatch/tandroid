// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ksc extends FrameLayout {
    public final noc a;
    public jsc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ksc(Activity activity, noc nocVar) {
        super(activity);
        this.a = nocVar;
        setWillNotDraw(true);
        jsc jscVar = new jsc(activity, nocVar);
        this.b = jscVar;
        addView(jscVar, uxe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, uxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, uxe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new r69(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new r69(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        jsc jscVar = new jsc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            r69 r69Var = new r69(i, i2, i2, true, null);
            jscVar.c = r69Var;
            r69Var.M(jscVar);
        } else {
            jscVar.a = new r69(i, i2, i2, true, null);
            r69 r69Var2 = new r69(i, i2, i2, true, null);
            jscVar.b = r69Var2;
            r69Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        jscVar.a(i3, z, false);
        jscVar.setAlpha(0.0f);
        jscVar.setOnBtnClickedListener(this.b.y);
        addView(jscVar, uxe.a(53.5f, 53.5f, 1));
        jsc jscVar2 = this.b;
        this.b = jscVar;
        jscVar.animate().alpha(1.0f).setDuration(250L).start();
        jscVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ji8((Object) this, (Object) jscVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new r69(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new r69(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = yo8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new r69(R.raw.camera_flip2, M, M, true, null);
                    jsc jscVar = this.b;
                    jscVar.c.M(jscVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        jsc jscVar2 = this.b;
                        z3 = z == jscVar2.w;
                        r69 r69Var = z ? jscVar2.b : jscVar2.a;
                        r69Var.M(jscVar2);
                        r69Var.u0 = new fsc(this, M, (byte) 1);
                        r69Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        jsc jscVar3 = this.b;
                        z3 = z == jscVar3.w;
                        r69 r69Var2 = z ? jscVar3.b : jscVar3.a;
                        r69Var2.M(jscVar3);
                        r69Var2.u0 = new fsc(this, M, (byte) 0);
                        r69Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new r69(R.raw.video_stop, M, M, true, null);
                this.b.b = new r69(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                jsc jscVar4 = this.b;
                jscVar4.b.M(jscVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = yo8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : ve6.M0(2131742883, null) : ve6.M0(2131743147, null) : z ? ve6.M0(2131742882, null) : ve6.M0(2131742881, null) : ve6.M0(2131743050, null) : z ? ve6.M0(2131742874, null) : ve6.M0(2131742937, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new ji8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(gl.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new qeb(this, (byte) 25)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new r69(R.raw.call_mute, M, M, true, null);
            this.b.b = new r69(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            jsc jscVar5 = this.b;
            jscVar5.b.M(jscVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = yo8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new ji8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(gl.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new qeb(this, (byte) 25)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(isc iscVar) {
        this.b.setOnBtnClickedListener(iscVar);
    }
}
