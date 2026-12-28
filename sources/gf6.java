// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gf6 extends y6a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ gf6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // y6a
    public final boolean a() {
        return i() > 0;
    }

    @Override // y6a
    public final boolean b() {
        return i() < h();
    }

    @Override // y6a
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
                a7a a7aVar = ((if6) this.e).h;
                float f = min / 100.0f;
                a7aVar.y.o(true, f);
                a7aVar.setProgress(f);
                break;
            case 1:
                if (((pl8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((pl8) this.e).s.j8 - 1, min))) != ((pl8) this.e).s.i8) {
                    pl8 pl8Var = (pl8) this.e;
                    pl8Var.r = pl8Var.s.i8;
                    ((pl8) this.e).s.i8 = max;
                    ((pl8) this.e).s.N();
                    ((pl8) this.e).invalidate();
                    int i2 = ((pl8) this.e).s.i8;
                    pl8 pl8Var2 = (pl8) this.e;
                    if (i2 != pl8Var2.r) {
                        pl8Var2.s.y1(1);
                        break;
                    }
                }
                break;
            default:
                ((cva) this.e).setOption(min);
                break;
        }
    }

    @Override // y6a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ki6.M0(2131754730, "AccDescrVideoQuality"));
                if (((pl8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((pl8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((pl8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((pl8) this.e).h);
                sb.append(" – ");
                sb.append(((pl8) this.e).n);
                return sb.toString();
            case 2:
                cva cvaVar = (cva) this.e;
                int i = cvaVar.M;
                String[] strArr = cvaVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // y6a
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
                return Math.max(0, ((pl8) this.e).s.j8 - 1);
            default:
                return ((cva) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return crh.c();
            case 1:
                return ((pl8) this.e).s.i8;
            default:
                return ((cva) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ki6.M0(2131748507, null));
                sb.append(", ");
                int c = crh.c();
                if (c <= 0) {
                    sb.append(ki6.M0(2131748515, null));
                } else if (c >= 100) {
                    sb.append(ki6.M0(2131748514, null));
                } else {
                    sb.append(ki6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((if6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
