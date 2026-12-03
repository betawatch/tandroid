// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jc6 extends c4a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ jc6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // c4a
    public final boolean a() {
        return i() > 0;
    }

    @Override // c4a
    public final boolean b() {
        return i() < h();
    }

    @Override // c4a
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
                e4a e4aVar = ((lc6) this.e).h;
                float f = min / 100.0f;
                e4aVar.y.n(true, f);
                e4aVar.setProgress(f);
                break;
            case 1:
                if (((ii8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((ii8) this.e).s.f8 - 1, min))) != ((ii8) this.e).s.e8) {
                    ii8 ii8Var = (ii8) this.e;
                    ii8Var.r = ii8Var.s.e8;
                    ((ii8) this.e).s.e8 = max;
                    ((ii8) this.e).s.O();
                    ((ii8) this.e).invalidate();
                    int i2 = ((ii8) this.e).s.e8;
                    ii8 ii8Var2 = (ii8) this.e;
                    if (i2 != ii8Var2.r) {
                        ii8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((rsa) this.e).setOption(min);
                break;
        }
    }

    @Override // c4a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(of6.M0(2131754730, "AccDescrVideoQuality"));
                if (((ii8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((ii8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((ii8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((ii8) this.e).h);
                sb.append(" – ");
                sb.append(((ii8) this.e).n);
                return sb.toString();
            case 2:
                rsa rsaVar = (rsa) this.e;
                int i = rsaVar.J;
                String[] strArr = rsaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // c4a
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
                return Math.max(0, ((ii8) this.e).s.f8 - 1);
            default:
                return ((rsa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return fc6.c();
            case 1:
                return ((ii8) this.e).s.e8;
            default:
                return ((rsa) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(of6.M0(2131748611, null));
                sb.append(", ");
                int c = fc6.c();
                if (c <= 0) {
                    sb.append(of6.M0(2131748619, null));
                } else if (c >= 100) {
                    sb.append(of6.M0(2131748618, null));
                } else {
                    sb.append(of6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((lc6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
