// default package

import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bt0 extends at0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public bt0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override // at0
    public final int a() {
        t5c t5cVar = this.a.style;
        if (t5cVar == null) {
            return 1;
        }
        if (t5cVar.bg_success) {
            return 3;
        }
        if (t5cVar.bg_danger) {
            return 4;
        }
        return t5cVar.bg_primary ? 2 : 1;
    }

    @Override // at0
    public final long b() {
        t5c t5cVar = this.a.style;
        if (t5cVar != null) {
            return t5cVar.icon;
        }
        return 0L;
    }

    @Override // at0
    public final String d() {
        return this.a.text;
    }
}
