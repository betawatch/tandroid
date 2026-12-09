// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1a implements we9, ye9, vl3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ b1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.c0().a = !r9.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.c0().b = !r9.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (((d1a) arrayList.get(i)).a != 1) {
            if (((d1a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d1a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((d1a) arrayList.get(i)).a == 4) {
                de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), kh6.M0(2131747579, null), kh6.M0(2131747580, null), kh6.M0(2131751556, null), new ku9(saveToGallerySettingsActivity, (byte) 8), null).a;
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
        bm3 bm3Var = new bm3(bundle2);
        bm3Var.E2 = new b1a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(bm3Var);
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((ll7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    @Override // ye9
    public final void j() {
    }

    @Override // ye9
    public final void o(float f) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }

    @Override // ye9
    public final boolean c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((d1a) arrayList.get(i)).a != 2) {
            return false;
        }
        f1a f1aVar = ((d1a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, kh6.M0(2131751238, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, kh6.M0(2131751500, null), false, null);
        int i2 = nwb.p7;
        c2.d(nwb.x0(null, i2, false), nwb.x0(null, i2, false));
        o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ue((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new n15(saveToGallerySettingsActivity, N, f1aVar, (byte) 19));
        return true;
    }
}
