package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        bg2 bg2Var = new bg2();
        bg2Var.a = new ArrayList();
        bg2Var.g = new xj6();
        bg2Var.h = new xj6();
        bg2Var.b = applicationContext;
        eve.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        bg2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            bg2Var.d = l5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        bg2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || bg2Var.d == null;
        return bg2Var;
    }
}
