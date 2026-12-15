// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ff6 extends t7a {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ ff6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // t7a
    public final boolean a() {
        return i() > 0;
    }

    @Override // t7a
    public final boolean b() {
        return i() < h();
    }

    @Override // t7a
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
                v7a v7aVar = ((hf6) this.e).h;
                float f = min / 100.0f;
                v7aVar.y.k(true, f);
                v7aVar.setProgress(f);
                break;
            case 1:
                if (((cm8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((cm8) this.e).s.g8 - 1, min))) != ((cm8) this.e).s.f8) {
                    cm8 cm8Var = (cm8) this.e;
                    cm8Var.r = cm8Var.s.f8;
                    ((cm8) this.e).s.f8 = max;
                    ((cm8) this.e).s.O();
                    ((cm8) this.e).invalidate();
                    int i2 = ((cm8) this.e).s.f8;
                    cm8 cm8Var2 = (cm8) this.e;
                    if (i2 != cm8Var2.r) {
                        cm8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((swa) this.e).setOption(min);
                break;
        }
    }

    @Override // t7a
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ki6.M0(2131754730, "AccDescrVideoQuality"));
                if (((cm8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((cm8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((cm8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((cm8) this.e).h);
                sb.append(" – ");
                sb.append(((cm8) this.e).n);
                return sb.toString();
            case 2:
                swa swaVar = (swa) this.e;
                int i = swaVar.J;
                String[] strArr = swaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // t7a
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
                return Math.max(0, ((cm8) this.e).s.g8 - 1);
            default:
                return ((swa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return bf6.c();
            case 1:
                return ((cm8) this.e).s.f8;
            default:
                return ((swa) this.e).J;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ki6.M0(2131748586, null));
                sb.append(", ");
                int c = bf6.c();
                if (c <= 0) {
                    sb.append(ki6.M0(2131748594, null));
                } else if (c >= 100) {
                    sb.append(ki6.M0(2131748593, null));
                } else {
                    sb.append(ki6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((hf6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
