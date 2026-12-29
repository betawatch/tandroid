// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kf6 extends u8a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ kf6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // u8a
    public final boolean a() {
        return i() > 0;
    }

    @Override // u8a
    public final boolean b() {
        return i() < h();
    }

    @Override // u8a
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
                w8a w8aVar = ((mf6) this.e).h;
                float f = min / 100.0f;
                w8aVar.y.o(true, f);
                w8aVar.setProgress(f);
                break;
            case 1:
                if (((hn8) this.e).s.n8 > 0 && (max = Math.max(0, Math.min(((hn8) this.e).s.n8 - 1, min))) != ((hn8) this.e).s.m8) {
                    hn8 hn8Var = (hn8) this.e;
                    hn8Var.r = hn8Var.s.m8;
                    ((hn8) this.e).s.m8 = max;
                    ((hn8) this.e).s.N();
                    ((hn8) this.e).invalidate();
                    int i2 = ((hn8) this.e).s.m8;
                    hn8 hn8Var2 = (hn8) this.e;
                    if (i2 != hn8Var2.r) {
                        hn8Var2.s.y1(1);
                        break;
                    }
                }
                break;
            default:
                ((xwa) this.e).setOption(min);
                break;
        }
    }

    @Override // u8a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(fj6.M0(2131754730, "AccDescrVideoQuality"));
                if (((hn8) this.e).s.n8 > 0) {
                    sb.append(", ");
                    sb.append(((hn8) this.e).s.m8 + 1);
                    sb.append(" / ");
                    sb.append(((hn8) this.e).s.n8);
                }
                sb.append(", ");
                sb.append(((hn8) this.e).h);
                sb.append(" – ");
                sb.append(((hn8) this.e).n);
                return sb.toString();
            case 2:
                xwa xwaVar = (xwa) this.e;
                int i = xwaVar.M;
                String[] strArr = xwaVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // u8a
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
                return Math.max(0, ((hn8) this.e).s.n8 - 1);
            default:
                return ((xwa) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return tuh.c();
            case 1:
                return ((hn8) this.e).s.m8;
            default:
                return ((xwa) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(fj6.M0(2131748504, null));
                sb.append(", ");
                int c = tuh.c();
                if (c <= 0) {
                    sb.append(fj6.M0(2131748512, null));
                } else if (c >= 100) {
                    sb.append(fj6.M0(2131748511, null));
                } else {
                    sb.append(fj6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((mf6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
