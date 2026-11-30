// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class b34 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        jpa jpaVar = new jpa(context, null);
        this.fragmentView = jpaVar;
        return jpaVar;
    }
}
