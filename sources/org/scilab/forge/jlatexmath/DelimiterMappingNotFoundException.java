package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class DelimiterMappingNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = 273456491396361682L;

    public DelimiterMappingNotFoundException(char c) {
        super("No mapping found for the character '" + c + "'! Insert a <Map>-element in 'TeXFormulaSettings.xml'.");
    }
}
