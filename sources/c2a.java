// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2a implements tf9, vf9, im3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ c2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.d0().a = !r9.a;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.d0().b = !r9.b;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
            return;
        }
        if (((e2a) arrayList.get(i)).a != 1) {
            if (((e2a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((e2a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((e2a) arrayList.get(i)).a == 4) {
                de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), ii6.M0(2131747555, null), ii6.M0(2131747556, null), ii6.M0(2131751557, null), new jv9(saveToGallerySettingsActivity, (byte) 9), null).a;
                deVar.show();
                deVar.i();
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
        om3 om3Var = new om3(bundle2);
        om3Var.E2 = new c2a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(om3Var);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((zl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vf9
    public final void e() {
    }

    @Override // vf9
    public final void h(float f) {
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }

    @Override // vf9
    public final boolean g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((e2a) arrayList.get(i)).a != 2) {
            return false;
        }
        g2a g2aVar = ((e2a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, ii6.M0(2131751239, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ii6.M0(2131751501, null), false, null);
        int i2 = eyb.j7;
        c2.d(eyb.v0(null, i2, false), eyb.v0(null, i2, false));
        o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ue((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new ux4(saveToGallerySettingsActivity, N, g2aVar, (byte) 20));
        return true;
    }
}
