// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex9 implements gb9, ib9, dl3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ ex9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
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
        if (((fx9) arrayList.get(i)).a != 1) {
            if (((fx9) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((fx9) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((fx9) arrayList.get(i)).a == 4) {
                bf bfVar = sk.L(saveToGallerySettingsActivity.getParentActivity(), rf6.M0(2131747445, null), rf6.M0(2131747446, null), rf6.M0(2131751521, null), new jj9(saveToGallerySettingsActivity, (byte) 18), null).a;
                bfVar.show();
                bfVar.i();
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
        jl3 jl3Var = new jl3(bundle2);
        jl3Var.H2 = new ex9(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(jl3Var);
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((vi7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override // ib9
    public final void g() {
    }

    @Override // ib9
    public final void h(float f) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((fx9) arrayList.get(i)).a != 2) {
            return false;
        }
        hx9 hx9Var = ((fx9) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, rf6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, rf6.M0(2131751465, null), false, null);
        int i2 = ave.j7;
        c2.d(ave.v0(null, i2, false), ave.v0(null, i2, false));
        o8 N = sk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ag((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new v05(saveToGallerySettingsActivity, N, hx9Var, (byte) 19));
        return true;
    }
}
