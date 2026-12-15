// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cf6 extends q7a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ cf6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // q7a
    public final boolean a() {
        return i() > 0;
    }

    @Override // q7a
    public final boolean b() {
        return i() < h();
    }

    @Override // q7a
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
                s7a s7aVar = ((ef6) this.e).h;
                float f = min / 100.0f;
                s7aVar.y.k(true, f);
                s7aVar.setProgress(f);
                break;
            case 1:
                if (((zl8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((zl8) this.e).s.g8 - 1, min))) != ((zl8) this.e).s.f8) {
                    zl8 zl8Var = (zl8) this.e;
                    zl8Var.r = zl8Var.s.f8;
                    ((zl8) this.e).s.f8 = max;
                    ((zl8) this.e).s.O();
                    ((zl8) this.e).invalidate();
                    int i2 = ((zl8) this.e).s.f8;
                    zl8 zl8Var2 = (zl8) this.e;
                    if (i2 != zl8Var2.r) {
                        zl8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((pwa) this.e).setOption(min);
                break;
        }
    }

    @Override // q7a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(hi6.M0(2131754730, "AccDescrVideoQuality"));
                if (((zl8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((zl8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((zl8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((zl8) this.e).h);
                sb.append(" – ");
                sb.append(((zl8) this.e).n);
                return sb.toString();
            case 2:
                pwa pwaVar = (pwa) this.e;
                int i = pwaVar.J;
                String[] strArr = pwaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // q7a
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
                return Math.max(0, ((zl8) this.e).s.g8 - 1);
            default:
                return ((pwa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ye6.c();
            case 1:
                return ((zl8) this.e).s.f8;
            default:
                return ((pwa) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(hi6.M0(2131748586, null));
                sb.append(", ");
                int c = ye6.c();
                if (c <= 0) {
                    sb.append(hi6.M0(2131748594, null));
                } else if (c >= 100) {
                    sb.append(hi6.M0(2131748593, null));
                } else {
                    sb.append(hi6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ef6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
