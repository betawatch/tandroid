// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kl6 extends ufa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ kl6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // ufa
    public final boolean a() {
        return i() > 0;
    }

    @Override // ufa
    public final boolean b() {
        return i() < h();
    }

    @Override // ufa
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
                wfa wfaVar = ((ml6) this.e).h;
                float f = min / 100.0f;
                wfaVar.y.o(true, f);
                wfaVar.setProgress(f);
                break;
            case 1:
                if (((at8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((at8) this.e).s.j8 - 1, min))) != ((at8) this.e).s.i8) {
                    at8 at8Var = (at8) this.e;
                    at8Var.r = at8Var.s.i8;
                    ((at8) this.e).s.i8 = max;
                    ((at8) this.e).s.N();
                    ((at8) this.e).invalidate();
                    int i2 = ((at8) this.e).s.i8;
                    at8 at8Var2 = (at8) this.e;
                    if (i2 != at8Var2.r) {
                        at8Var2.s.y1(1);
                        break;
                    }
                }
                break;
            default:
                ((f5b) this.e).setOption(min);
                break;
        }
    }

    @Override // ufa
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(oo6.M0(2131754730, "AccDescrVideoQuality"));
                if (((at8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((at8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((at8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((at8) this.e).h);
                sb.append(" – ");
                sb.append(((at8) this.e).n);
                return sb.toString();
            case 2:
                f5b f5bVar = (f5b) this.e;
                int i = f5bVar.M;
                String[] strArr = f5bVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // ufa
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
                return Math.max(0, ((at8) this.e).s.j8 - 1);
            default:
                return ((f5b) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return gl6.c();
            case 1:
                return ((at8) this.e).s.i8;
            default:
                return ((f5b) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(oo6.M0(2131748507, null));
                sb.append(", ");
                int c = gl6.c();
                if (c <= 0) {
                    sb.append(oo6.M0(2131748515, null));
                } else if (c >= 100) {
                    sb.append(oo6.M0(2131748514, null));
                } else {
                    sb.append(oo6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ml6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
