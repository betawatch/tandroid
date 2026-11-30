// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv9 implements a99, c99, xj3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ nv9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // xj3
    public final boolean E() {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.a0().a = !r9.a;
            saveToGallerySettingsActivity.b0();
            saveToGallerySettingsActivity.c0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.a0().b = !r9.b;
            saveToGallerySettingsActivity.b0();
            saveToGallerySettingsActivity.c0();
            return;
        }
        if (((pv9) arrayList.get(i)).a != 1) {
            if (((pv9) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((pv9) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((pv9) arrayList.get(i)).a == 4) {
                hd hdVar = ij.L(saveToGallerySettingsActivity.getParentActivity(), sc6.M0(2131747632, null), sc6.M0(2131747633, null), sc6.M0(2131751555, null), new d89(saveToGallerySettingsActivity, (byte) 24), null).a;
                hdVar.show();
                hdVar.h();
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("onlySelect", true);
        bundle2.putBoolean("checkCanWrite", false);
        int i2 = saveToGallerySettingsActivity.a;
        if (i2 == 2) {
            bundle2.putInt("dialogsType", 6);
        } else if (i2 == 4) {
            bundle2.putInt("dialogsType", 5);
        } else {
            bundle2.putInt("dialogsType", 4);
        }
        bundle2.putBoolean("allowGlobalSearch", false);
        dk3 dk3Var = new dk3(bundle2);
        dk3Var.E2 = new nv9(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(dk3Var);
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((qg7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override // c99
    public final void f() {
    }

    @Override // c99
    public final void h(float f) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((pv9) arrayList.get(i)).a != 2) {
            return false;
        }
        rv9 rv9Var = ((pv9) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, sc6.M0(2131751237, null), false, null);
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, sc6.M0(2131751499, null), false, null);
        int i2 = pqb.p7;
        c2.d(pqb.w0(null, i2, false), pqb.w0(null, i2, false));
        m8 N = ij.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new zd((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new ix4(saveToGallerySettingsActivity, N, rv9Var, (byte) 19));
        return true;
    }
}
