// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c8d extends FrameLayout {
    public final e4d a;
    public b8d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public c8d(Activity activity, e4d e4dVar) {
        super(activity);
        this.a = e4dVar;
        setWillNotDraw(true);
        b8d b8dVar = new b8d(activity, e4dVar);
        this.b = b8dVar;
        addView(b8dVar, zdf.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, zdf.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new bi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new bi9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        b8d b8dVar = new b8d(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            bi9 bi9Var = new bi9(i, i2, i2, true, null);
            b8dVar.c = bi9Var;
            bi9Var.N(b8dVar);
        } else {
            b8dVar.a = new bi9(i, i2, i2, true, null);
            bi9 bi9Var2 = new bi9(i, i2, i2, true, null);
            b8dVar.b = bi9Var2;
            bi9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        b8dVar.a(i3, z, false);
        b8dVar.setAlpha(0.0f);
        b8dVar.setOnBtnClickedListener(this.b.y);
        addView(b8dVar, zdf.a(53.5f, 53.5f, 1));
        b8d b8dVar2 = this.b;
        this.b = b8dVar;
        b8dVar.animate().alpha(1.0f).setDuration(250L).start();
        b8dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new sf8((Object) this, (Object) b8dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new bi9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new bi9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = cm.M(53.5f);
        int F = wz8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new bi9(R.raw.camera_flip2, M, M, true, null);
                    b8d b8dVar = this.b;
                    b8dVar.c.N(b8dVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        b8d b8dVar2 = this.b;
                        z3 = z == b8dVar2.w;
                        bi9 bi9Var = z ? b8dVar2.b : b8dVar2.a;
                        bi9Var.N(b8dVar2);
                        bi9Var.v0 = new x7d(this, M, (byte) 1);
                        bi9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        b8d b8dVar3 = this.b;
                        z3 = z == b8dVar3.w;
                        bi9 bi9Var2 = z ? b8dVar3.b : b8dVar3.a;
                        bi9Var2.N(b8dVar3);
                        bi9Var2.v0 = new x7d(this, M, (byte) 0);
                        bi9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new bi9(R.raw.video_stop, M, M, true, null);
                this.b.b = new bi9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                b8d b8dVar4 = this.b;
                b8dVar4.b.N(b8dVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = wz8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : on6.M0(2131742757, null) : on6.M0(2131743021, null) : z ? on6.M0(2131742756, null) : on6.M0(2131742755, null) : on6.M0(2131742924, null) : z ? on6.M0(2131742748, null) : on6.M0(2131742811, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-cm.M(4.0f)).setDuration(140L).setListener(new sf8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(cm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new n7d(this, (byte) 2)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new bi9(R.raw.call_mute, M, M, true, null);
            this.b.b = new bi9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            b8d b8dVar5 = this.b;
            b8dVar5.b.N(b8dVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = wz8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-cm.M(4.0f)).setDuration(140L).setListener(new sf8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(cm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new n7d(this, (byte) 2)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(a8d a8dVar) {
        this.b.setOnBtnClickedListener(a8dVar);
    }
}
