// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e2a implements vf9, xf9, im3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ e2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // vf9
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
        if (((g2a) arrayList.get(i)).a != 1) {
            if (((g2a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((g2a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((g2a) arrayList.get(i)).a == 4) {
                de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), ki6.M0(2131747555, null), ki6.M0(2131747556, null), ki6.M0(2131751557, null), new du9(saveToGallerySettingsActivity, (byte) 10), null).a;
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
        om3Var.E2 = new e2a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(om3Var);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((bm7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // xf9
    public final void e() {
    }

    @Override // xf9
    public final void h(float f) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((g2a) arrayList.get(i)).a != 2) {
            return false;
        }
        i2a i2aVar = ((g2a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, ki6.M0(2131751239, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ki6.M0(2131751501, null), false, null);
        int i2 = gyb.j7;
        c2.d(gyb.v0(null, i2, false), gyb.v0(null, i2, false));
        o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ue((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new wx4(saveToGallerySettingsActivity, N, i2aVar, (byte) 20));
        return true;
    }
}
