// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1a implements ze9, bf9, tm3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ j1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // ze9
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
        if (((k1a) arrayList.get(i)).a != 1) {
            if (((k1a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((k1a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((k1a) arrayList.get(i)).a == 4) {
                ze zeVar = qk.L(saveToGallerySettingsActivity.getParentActivity(), ki6.M0(2131747478, null), ki6.M0(2131747479, null), ki6.M0(2131751521, null), new vm9(saveToGallerySettingsActivity, (byte) 19), null).a;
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
        zm3 zm3Var = new zm3(bundle2);
        zm3Var.H2 = new j1a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(zm3Var);
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((wl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    @Override // bf9
    public final void j() {
    }

    @Override // bf9
    public final void p(float f) {
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }

    @Override // bf9
    public final boolean e(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((k1a) arrayList.get(i)).a != 2) {
            return false;
        }
        m1a m1aVar = ((k1a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, ki6.M0(2131751203, null), false, null);
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ki6.M0(2131751465, null), false, null);
        int i2 = aje.j7;
        c2.d(aje.v0(null, i2, false), aje.v0(null, i2, false));
        m8 N = qk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new yf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new k35(saveToGallerySettingsActivity, N, m1aVar, (byte) 19));
        return true;
    }
}
