// default package

import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ds0 extends cs0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public ds0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override // cs0
    public final int a() {
        lac lacVar = this.a.style;
        if (lacVar == null) {
            return 1;
        }
        if (lacVar.bg_success) {
            return 3;
        }
        if (lacVar.bg_danger) {
            return 4;
        }
        return lacVar.bg_primary ? 2 : 1;
    }

    @Override // cs0
    public final long b() {
        lac lacVar = this.a.style;
        if (lacVar != null) {
            return lacVar.icon;
        }
        return 0L;
    }

    @Override // cs0
    public final String d() {
        return this.a.text;
    }
}
