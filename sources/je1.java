// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class je1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ ke1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je1(ke1 ke1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = ke1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final trb getResourcesProvider() {
        byte b = this.N1;
        ke1 ke1Var = this.O1;
        switch (b) {
        }
        return ke1Var.d;
    }
}
