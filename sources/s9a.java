// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s9a implements qm9, sm9, vo3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ s9a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.j0().a = !r9.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.j0().b = !r9.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
            return;
        }
        if (((u9a) arrayList.get(i)).a != 1) {
            if (((u9a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((u9a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((u9a) arrayList.get(i)).a == 4) {
                ee eeVar = ek.L(saveToGallerySettingsActivity.getParentActivity(), on6.M0(2131747519, null), on6.M0(2131747520, null), on6.M0(2131751557, null), new w0a(saveToGallerySettingsActivity, (byte) 11), null).a;
                eeVar.show();
                eeVar.i();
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
        bp3 bp3Var = new bp3(bundle2);
        bp3Var.H2 = new s9a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(bp3Var);
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((rr7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    @Override // sm9
    public final void e() {
    }

    @Override // sm9
    public final void j(float f) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((u9a) arrayList.get(i)).a != 2) {
            return false;
        }
        w9a w9aVar = ((u9a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, on6.M0(2131751239, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, on6.M0(2131751501, null), false, null);
        int i2 = j6c.j7;
        c2.d(j6c.v0(null, i2, false), j6c.v0(null, i2, false));
        o8 N = ek.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ve((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new i65(saveToGallerySettingsActivity, N, w9aVar, (byte) 19));
        return true;
    }
}
