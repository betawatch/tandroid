// default package

import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bt0 extends at0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public bt0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override // at0
    public final int a() {
        m4c m4cVar = this.a.style;
        if (m4cVar == null) {
            return 1;
        }
        if (m4cVar.bg_success) {
            return 3;
        }
        if (m4cVar.bg_danger) {
            return 4;
        }
        return m4cVar.bg_primary ? 2 : 1;
    }

    @Override // at0
    public final long b() {
        m4c m4cVar = this.a.style;
        if (m4cVar != null) {
            return m4cVar.icon;
        }
        return 0L;
    }

    @Override // at0
    public final String d() {
        return this.a.text;
    }
}
