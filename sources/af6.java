// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class af6 extends n7a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ af6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // n7a
    public final boolean a() {
        return i() > 0;
    }

    @Override // n7a
    public final boolean b() {
        return i() < h();
    }

    @Override // n7a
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
                p7a p7aVar = ((cf6) this.e).h;
                float f = min / 100.0f;
                p7aVar.y.k(true, f);
                p7aVar.setProgress(f);
                break;
            case 1:
                if (((wl8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((wl8) this.e).s.g8 - 1, min))) != ((wl8) this.e).s.f8) {
                    wl8 wl8Var = (wl8) this.e;
                    wl8Var.r = wl8Var.s.f8;
                    ((wl8) this.e).s.f8 = max;
                    ((wl8) this.e).s.O();
                    ((wl8) this.e).invalidate();
                    int i2 = ((wl8) this.e).s.f8;
                    wl8 wl8Var2 = (wl8) this.e;
                    if (i2 != wl8Var2.r) {
                        wl8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((mwa) this.e).setOption(min);
                break;
        }
    }

    @Override // n7a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(fi6.M0(2131754730, "AccDescrVideoQuality"));
                if (((wl8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((wl8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((wl8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((wl8) this.e).h);
                sb.append(" – ");
                sb.append(((wl8) this.e).n);
                return sb.toString();
            case 2:
                mwa mwaVar = (mwa) this.e;
                int i = mwaVar.J;
                String[] strArr = mwaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // n7a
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
                return Math.max(0, ((wl8) this.e).s.g8 - 1);
            default:
                return ((mwa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return we6.c();
            case 1:
                return ((wl8) this.e).s.f8;
            default:
                return ((mwa) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(fi6.M0(2131748586, null));
                sb.append(", ");
                int c = we6.c();
                if (c <= 0) {
                    sb.append(fi6.M0(2131748594, null));
                } else if (c >= 100) {
                    sb.append(fi6.M0(2131748593, null));
                } else {
                    sb.append(fi6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((cf6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
