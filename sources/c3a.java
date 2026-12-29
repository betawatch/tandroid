// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c3a implements rg9, tg9, um3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ c3a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.k0().a = !r9.a;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.k0().b = !r9.b;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
            return;
        }
        if (((d3a) arrayList.get(i)).a != 1) {
            if (((d3a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d3a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((d3a) arrayList.get(i)).a == 4) {
                ze zeVar = qk.L(saveToGallerySettingsActivity.getParentActivity(), fj6.M0(2131747445, null), fj6.M0(2131747446, null), fj6.M0(2131751521, null), new um9(saveToGallerySettingsActivity, (byte) 21), null).a;
                zeVar.show();
                zeVar.i();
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
        an3 an3Var = new an3(bundle2);
        an3Var.H2 = new c3a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(an3Var);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((bn7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // tg9
    public final void j() {
    }

    @Override // tg9
    public final void p(float f) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((d3a) arrayList.get(i)).a != 2) {
            return false;
        }
        f3a f3aVar = ((d3a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, fj6.M0(2131751203, null), false, null);
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, fj6.M0(2131751465, null), false, null);
        int i2 = yle.j7;
        c2.d(yle.v0(null, i2, false), yle.v0(null, i2, false));
        m8 N = qk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new yf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new l35(saveToGallerySettingsActivity, N, f3aVar, (byte) 19));
        return true;
    }
}
