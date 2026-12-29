// default package

import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ds0 extends cs0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public ds0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override // cs0
    public final int a() {
        cdc cdcVar = this.a.style;
        if (cdcVar == null) {
            return 1;
        }
        if (cdcVar.bg_success) {
            return 3;
        }
        if (cdcVar.bg_danger) {
            return 4;
        }
        return cdcVar.bg_primary ? 2 : 1;
    }

    @Override // cs0
    public final long b() {
        cdc cdcVar = this.a.style;
        if (cdcVar != null) {
            return cdcVar.icon;
        }
        return 0L;
    }

    @Override // cs0
    public final String d() {
        return this.a.text;
    }
}
