package androidx.car.app.model;

import androidx.car.app.model.SearchCallbackDelegateImpl;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SearchCallbackDelegateImpl.SearchCallbackStub b;
    public final /* synthetic */ String c;

    public /* synthetic */ f(SearchCallbackDelegateImpl.SearchCallbackStub searchCallbackStub, String str, byte b) {
        this.a = b;
        this.b = searchCallbackStub;
        this.c = str;
    }

    @Override // sg9
    public final Object a() {
        Object lambda$onSearchSubmitted$1;
        Object lambda$onSearchTextChanged$0;
        byte b = this.a;
        String str = this.c;
        SearchCallbackDelegateImpl.SearchCallbackStub searchCallbackStub = this.b;
        switch (b) {
            case 0:
                lambda$onSearchSubmitted$1 = searchCallbackStub.lambda$onSearchSubmitted$1(str);
                return lambda$onSearchSubmitted$1;
            default:
                lambda$onSearchTextChanged$0 = searchCallbackStub.lambda$onSearchTextChanged$0(str);
                return lambda$onSearchTextChanged$0;
        }
    }
}
