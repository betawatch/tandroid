package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        xg2 xg2Var = new xg2();
        xg2Var.a = new ArrayList();
        xg2Var.g = new ik6();
        xg2Var.h = new ik6();
        xg2Var.b = applicationContext;
        xrb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        xg2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            xg2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        xg2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || xg2Var.d == null;
        return xg2Var;
    }
}
