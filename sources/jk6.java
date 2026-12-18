// default package

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jk6 extends kfa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ View e;

    public /* synthetic */ jk6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override // kfa
    public final boolean a() {
        return i() > 0;
    }

    @Override // kfa
    public final boolean b() {
        return i() < h();
    }

    @Override // kfa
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
                nfa nfaVar = ((lk6) this.e).h;
                float f = min / 100.0f;
                nfaVar.y.n(true, f);
                nfaVar.setProgress(f);
                break;
            case 1:
                if (((rs8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((rs8) this.e).s.j8 - 1, min))) != ((rs8) this.e).s.i8) {
                    rs8 rs8Var = (rs8) this.e;
                    rs8Var.r = rs8Var.s.i8;
                    ((rs8) this.e).s.i8 = max;
                    ((rs8) this.e).s.N();
                    ((rs8) this.e).invalidate();
                    int i2 = ((rs8) this.e).s.i8;
                    rs8 rs8Var2 = (rs8) this.e;
                    if (i2 != rs8Var2.r) {
                        rs8Var2.s.x1(1);
                        break;
                    }
                }
                break;
            default:
                ((o4b) this.e).setOption(min);
                break;
        }
    }

    @Override // kfa
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(on6.M0(2131754730, "AccDescrVideoQuality"));
                if (((rs8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((rs8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((rs8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((rs8) this.e).h);
                sb.append(" – ");
                sb.append(((rs8) this.e).n);
                return sb.toString();
            case 2:
                o4b o4bVar = (o4b) this.e;
                int i = o4bVar.M;
                String[] strArr = o4bVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override // kfa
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
                return Math.max(0, ((rs8) this.e).s.j8 - 1);
            default:
                return ((o4b) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return fk6.c();
            case 1:
                return ((rs8) this.e).s.i8;
            default:
                return ((o4b) this.e).M;
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(on6.M0(2131748550, null));
                sb.append(", ");
                int c = fk6.c();
                if (c <= 0) {
                    sb.append(on6.M0(2131748558, null));
                } else if (c >= 100) {
                    sb.append(on6.M0(2131748557, null));
                } else {
                    sb.append(on6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((lk6) this.e).setContentDescription(sb);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }
}
