// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ml6 extends tga {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ ml6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // tga
    public final boolean a() {
        return i() > 0;
    }

    @Override // tga
    public final boolean b() {
        return i() < h();
    }

    @Override // tga
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                vga vgaVar = ((ol6) this.e).h;
                float f = min / 100.0f;
                vgaVar.y.o(true, f);
                vgaVar.setProgress(f);
                break;
            case 1:
                if (((au8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((au8) this.e).s.j8 - 1, min))) != ((au8) this.e).s.i8) {
                    au8 au8Var = (au8) this.e;
                    au8Var.r = au8Var.s.i8;
                    ((au8) this.e).s.i8 = max;
                    ((au8) this.e).s.N();
                    ((au8) this.e).invalidate();
                    int i2 = ((au8) this.e).s.i8;
                    au8 au8Var2 = (au8) this.e;
                    if (i2 != au8Var2.r) {
                        au8Var2.s.y1(1);
                        break;
                    }
                }
                break;
            default:
                ((e6b) this.e).setOption(min);
                break;
        }
    }

    @Override // tga
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(qo6.M0(2131754730, "AccDescrVideoQuality"));
                if (((au8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((au8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((au8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((au8) this.e).h);
                sb.append(" – ");
                sb.append(((au8) this.e).n);
                return sb.toString();
            case 2:
                e6b e6bVar = (e6b) this.e;
                int i = e6bVar.M;
                String[] strArr = e6bVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // tga
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                break;
            default:
                super.e(view, accessibilityNodeInfo);
                break;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((au8) this.e).s.j8 - 1);
            default:
                return ((e6b) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return il6.c();
            case 1:
                return ((au8) this.e).s.i8;
            default:
                return ((e6b) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(qo6.M0(2131748507, null));
                sb.append(", ");
                int c = il6.c();
                if (c <= 0) {
                    sb.append(qo6.M0(2131748515, null));
                } else if (c >= 100) {
                    sb.append(qo6.M0(2131748514, null));
                } else {
                    sb.append(qo6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ol6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
