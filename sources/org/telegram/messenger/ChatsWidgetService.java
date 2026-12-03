package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ci2 ci2Var = new ci2();
        ci2Var.a = new ArrayList();
        ci2Var.g = new am6();
        ci2Var.h = new am6();
        ci2Var.b = applicationContext;
        xtb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ci2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ci2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ci2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ci2Var.d == null;
        return ci2Var;
    }
}
